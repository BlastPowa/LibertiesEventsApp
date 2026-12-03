package com.example.libertiesevents;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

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
        String description = text(R.id.descriptionInput);
        String category = text(R.id.categoryInput);
        String organiser = text(R.id.organiserInput);
        String organiserEmail = text(R.id.organiserEmailInput);
        String venue = text(R.id.venueInput);
        String address = text(R.id.addressInput);
        String eircode = text(R.id.eircodeInput);
        String area = text(R.id.areaInput);
        String date = text(R.id.dateInput);
        String startTime = text(R.id.startInput);
        String endTime = text(R.id.endInput);
        String recurrence = text(R.id.recurrenceInput);
        String access = text(R.id.accessInput);
        CheckBox freeCheck = findViewById(R.id.freeCheck);

        if (title.isEmpty() || category.isEmpty() || organiser.isEmpty() || venue.isEmpty()
                || address.isEmpty() || date.isEmpty() || startTime.isEmpty() || endTime.isEmpty()) {
            Toast.makeText(this, R.string.fill_in_all, Toast.LENGTH_SHORT).show();
            return;
        }

        String start = date + "T" + startTime + ":00Z";
        String end = date + "T" + endTime + ":00Z";
        try {
            Instant.parse(start);
            Instant.parse(end);
        } catch (DateTimeParseException e) {
            Toast.makeText(this, R.string.check_date, Toast.LENGTH_LONG).show();
            return;
        }

        int capacity;
        double lat;
        double lng;
        try {
            capacity = Integer.parseInt(text(R.id.capacityInput));
            lat = Double.parseDouble(text(R.id.latInput));
            lng = Double.parseDouble(text(R.id.lngInput));
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.check_numbers, Toast.LENGTH_LONG).show();
            return;
        }

        if (recurrence.isEmpty()) {
            recurrence = "once";
        }

        ArrayList<String> accessibility = new ArrayList<>();
        for (String item : access.split(",")) {
            if (!item.trim().isEmpty()) {
                accessibility.add(item.trim());
            }
        }
        if (accessibility.isEmpty()) {
            accessibility.add(getString(R.string.none_listed));
        }

        DatabaseReference database = FirebaseDatabase.getInstance().getReference();
        DatabaseReference partnerRef = database.child("partners").push();
        partnerRef.setValue(new Partner(organiser, organiserEmail));

        Event event = new Event(title, description, category, partnerRef.getKey(), start, end, recurrence,
                venue, address, eircode, area, lat, lng, capacity, freeCheck.isChecked(), accessibility);
        database.child("events").push().setValue(event);

        Toast.makeText(this, R.string.event_saved, Toast.LENGTH_SHORT).show();
        finish();
    }
}
