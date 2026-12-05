package com.example.libertiesevents;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.FirebaseDatabase;

import java.time.Instant;

public class AddEventActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        Button saveButton = findViewById(R.id.saveButton);
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveEvent();
            }
        });
    }

    private String text(int id) {
        EditText input = findViewById(id);
        return input.getText().toString().trim();
    }

    private void saveEvent() {
        String title = text(R.id.titleInput);
        String category = text(R.id.categoryInput);
        String organiser = text(R.id.organiserInput);
        String venue = text(R.id.venueInput);
        String start = text(R.id.dateInput) + "T" + text(R.id.startInput) + ":00Z";
        String end = text(R.id.dateInput) + "T" + text(R.id.endInput) + ":00Z";

        if (title.isEmpty() || category.isEmpty() || organiser.isEmpty() || venue.isEmpty()) {
            Toast.makeText(this, R.string.fill_in_all, Toast.LENGTH_SHORT).show();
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
            Toast.makeText(this, R.string.check_input, Toast.LENGTH_LONG).show();
            return;
        }

        Event event = new Event(title, text(R.id.descriptionInput), category, organiser, start, end, venue, lat, lng);
        FirebaseDatabase.getInstance().getReference("events").push().setValue(event);
        Toast.makeText(this, R.string.event_saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
