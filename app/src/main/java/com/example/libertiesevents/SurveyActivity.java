package com.example.libertiesevents;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class SurveyActivity extends AppCompatActivity {
    private final ArrayList<EditText> answerInputs = new ArrayList<>();
    private String eventId;
    private String uid;
    private TextView surveyTitle;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey);

        eventId = getIntent().getStringExtra("eventId");
        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        surveyTitle = findViewById(R.id.surveyTitle);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendAnswers();
            }
        });

        FirebaseDatabase.getInstance().getReference("surveys").child(eventId)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Survey survey = snapshot.getValue(Survey.class);
                        if (survey == null) {
                            surveyTitle.setText(R.string.no_survey);
                        } else {
                            showSurvey(survey);
                            checkAnswered();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(SurveyActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void showSurvey(Survey survey) {
        surveyTitle.setText(survey.getTitle());
        LinearLayout questionsLayout = findViewById(R.id.questionsLayout);
        for (String question : survey.getQuestions()) {
            TextView questionText = new TextView(this);
            questionText.setText(question);
            questionText.setPadding(0, 24, 0, 0);
            questionsLayout.addView(questionText);

            EditText answerInput = new EditText(this);
            answerInput.setHint(R.string.your_answer);
            questionsLayout.addView(answerInput);
            answerInputs.add(answerInput);
        }
        submitButton.setVisibility(View.VISIBLE);
    }

    private void checkAnswered() {
        FirebaseDatabase.getInstance().getReference("surveyResponses").child(eventId).child(uid)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            submitButton.setEnabled(false);
                            submitButton.setText(R.string.already_answered);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(SurveyActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void sendAnswers() {
        ArrayList<String> answers = new ArrayList<>();
        for (EditText input : answerInputs) {
            String answer = input.getText().toString().trim();
            if (answer.isEmpty()) {
                Toast.makeText(this, R.string.fill_in_all, Toast.LENGTH_SHORT).show();
                return;
            }
            answers.add(answer);
        }

        FirebaseDatabase.getInstance().getReference("surveyResponses").child(eventId).child(uid)
                .setValue(answers);
        Toast.makeText(this, R.string.thanks_feedback, Toast.LENGTH_SHORT).show();
        finish();
    }
}
