package com.example.libertiesevents;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class AddSurveyActivity extends AppCompatActivity {
    private String eventId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_survey);

        eventId = getIntent().getStringExtra("eventId");

        Button publishButton = findViewById(R.id.publishButton);
        publishButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveSurvey();
            }
        });
    }

    private void saveSurvey() {
        EditText titleInput = findViewById(R.id.surveyTitleInput);
        EditText questionsInput = findViewById(R.id.questionsInput);
        String title = titleInput.getText().toString().trim();

        ArrayList<String> questions = new ArrayList<>();
        for (String line : questionsInput.getText().toString().split("\n")) {
            if (!line.trim().isEmpty()) {
                questions.add(line.trim());
            }
        }

        if (title.isEmpty() || questions.isEmpty()) {
            Toast.makeText(this, R.string.fill_in_all, Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseDatabase.getInstance().getReference("surveys").child(eventId)
                .setValue(new Survey(title, questions));
        Toast.makeText(this, R.string.survey_saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
