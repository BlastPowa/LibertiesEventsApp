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
    private TextView surveyTitle;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey);

        String eventId = getIntent().getStringExtra("eventId");
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        surveyTitle = findViewById(R.id.surveyTitle);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(view -> {
            ArrayList<String> answers = new ArrayList<>();
            for (EditText input : answerInputs) {
                String answer = input.getText().toString().trim();
                if (answer.isEmpty()) {
                    Toast.makeText(this, "Please fill in every box", Toast.LENGTH_SHORT).show();
                    return;
                }
                answers.add(answer);
            }
            FirebaseDatabase.getInstance().getReference("surveyResponses").child(eventId).child(uid).setValue(answers);
            Toast.makeText(this, "Thanks for your feedback", Toast.LENGTH_SHORT).show();
            finish();
        });

        FirebaseDatabase.getInstance().getReference("surveys").child(eventId)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Survey survey = snapshot.getValue(Survey.class);
                        if (survey == null) {
                            surveyTitle.setText("No survey for this event yet");
                        } else {
                            showSurvey(survey);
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
            answerInput.setHint("Your answer");
            questionsLayout.addView(answerInput);
            answerInputs.add(answerInput);
        }
        submitButton.setVisibility(View.VISIBLE);
    }
}
