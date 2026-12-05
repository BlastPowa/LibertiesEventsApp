package com.example.libertiesevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.time.Instant;

public class DetailsActivity extends AppCompatActivity {
    private Event event;
    private String eventId;
    private DatabaseReference subscriptionRef;
    private boolean subscribed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        eventId = getIntent().getStringExtra("eventId");
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        DatabaseReference database = FirebaseDatabase.getInstance().getReference();
        subscriptionRef = database.child("subscriptions").child(uid).child(eventId);

        database.child("events").child(eventId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                event = snapshot.getValue(Event.class);
                showEvent();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DetailsActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        Button subscribeButton = findViewById(R.id.subscribeButton);
        subscribeButton.setOnClickListener(view -> {
            if (subscribed) {
                subscriptionRef.removeValue();
            } else {
                subscriptionRef.setValue(true);
            }
        });

        subscriptionRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                subscribed = snapshot.exists();
                subscribeButton.setText(subscribed ? "Unsubscribe" : "Subscribe");
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DetailsActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        Button calendarButton = findViewById(R.id.calendarButton);
        calendarButton.setOnClickListener(view -> addToCalendar());

        Button feedbackButton = findViewById(R.id.feedbackButton);
        feedbackButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, SurveyActivity.class);
            intent.putExtra("eventId", eventId);
            startActivity(intent);
        });

        Button writeSurveyButton = findViewById(R.id.writeSurveyButton);
        writeSurveyButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, AddSurveyActivity.class);
            intent.putExtra("eventId", eventId);
            startActivity(intent);
        });
        User.showIfAdmin(writeSurveyButton);
    }

    private void showEvent() {
        String start = event.getStart();
        TextView titleText = findViewById(R.id.titleText);
        TextView detailsText = findViewById(R.id.detailsText);
        titleText.setText(event.getTitle());
        detailsText.setText(event.getCategory()
                + "\n\nWhen\n" + start.substring(0, 10) + ", " + start.substring(11, 16) + " to " + event.getEnd().substring(11, 16)
                + "\n\nWhere\n" + event.getVenueName()
                + "\n\nOrganised by\n" + event.getOrganiser()
                + "\n\n" + event.getDescription());
    }

    private void addToCalendar() {
        if (event == null) {
            return;
        }
        Intent intent = new Intent(Intent.ACTION_INSERT);
        intent.setData(CalendarContract.Events.CONTENT_URI);
        intent.putExtra(CalendarContract.Events.TITLE, event.getTitle());
        intent.putExtra(CalendarContract.Events.EVENT_LOCATION, event.getVenueName());
        intent.putExtra(CalendarContract.Events.DESCRIPTION, event.getDescription());
        intent.putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, Instant.parse(event.getStart()).toEpochMilli());
        intent.putExtra(CalendarContract.EXTRA_EVENT_END_TIME, Instant.parse(event.getEnd()).toEpochMilli());
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No calendar app found on this phone", Toast.LENGTH_LONG).show();
        }
    }
}
