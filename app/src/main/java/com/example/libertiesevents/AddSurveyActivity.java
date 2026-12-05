package com.example.libertiesevents;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class AddSurveyActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_survey);

        String eventId = getIntent().getStringExtra("eventId");
        EditText titleInput = findViewById(R.id.surveyTitleInput);
        EditText questionsInput = findViewById(R.id.questionsInput);
        Button publishButton = findViewById(R.id.publishButton);

        publishButton.setOnClickListener(view -> {
            String title = titleInput.getText().toString().trim();
            ArrayList<String> questions = new ArrayList<>();
            for (String line : questionsInput.getText().toString().split("\n")) {
                if (!line.trim().isEmpty()) {
                    questions.add(line.trim());
                }
            }

            if (title.isEmpty() || questions.isEmpty()) {
                Toast.makeText(this, "Please fill in every box", Toast.LENGTH_SHORT).show();
                return;
            }

            FirebaseDatabase.getInstance().getReference("surveys").child(eventId).setValue(new Survey(title, questions));
            Toast.makeText(this, "Survey saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
