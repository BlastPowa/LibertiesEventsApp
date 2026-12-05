package com.example.libertiesevents;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.FirebaseDatabase;

import java.time.Instant;

public class AddEventActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        Spinner categoryInput = findViewById(R.id.categoryInput);
        Button saveButton = findViewById(R.id.saveButton);

        saveButton.setOnClickListener(view -> {
            String title = text(R.id.titleInput);
            String organiser = text(R.id.organiserInput);
            String venue = text(R.id.venueInput);
            String start = text(R.id.dateInput) + "T" + text(R.id.startInput) + ":00Z";
            String end = text(R.id.dateInput) + "T" + text(R.id.endInput) + ":00Z";

            if (title.isEmpty() || organiser.isEmpty() || venue.isEmpty()) {
                Toast.makeText(this, "Please fill in every box", Toast.LENGTH_SHORT).show();
                return;
            }

            double lat;
            double lng;
            try {
                Instant.parse(start);
                Instant.parse(end);
                lat = Double.parseDouble(text(R.id.latInput));
                lng = Double.parseDouble(text(R.id.lngInput));
            } catch (Exception e) {
                Toast.makeText(this, "Date must be like 2026-12-10, times like 18:00 and location as numbers", Toast.LENGTH_LONG).show();
                return;
            }

            Event event = new Event(title, text(R.id.descriptionInput), categoryInput.getSelectedItem().toString(),
                    organiser, start, end, venue, lat, lng);
            FirebaseDatabase.getInstance().getReference("events").push().setValue(event);
            Toast.makeText(this, "Event saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private String text(int id) {
        EditText input = findViewById(id);
        return input.getText().toString().trim();
    }
}
