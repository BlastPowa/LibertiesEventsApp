package com.example.libertiesevents;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class DetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        String eventId = getIntent().getStringExtra("eventId");
        FirebaseDatabase.getInstance().getReference("events").child(eventId)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Event event = snapshot.getValue(Event.class);
                        showEvent(event);
                        loadPartner(event.getPartnerId());
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(DetailsActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void loadPartner(String partnerId) {
        FirebaseDatabase.getInstance().getReference("partners").child(partnerId)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Partner partner = snapshot.getValue(Partner.class);
                        TextView organiserText = findViewById(R.id.organiserText);
                        organiserText.setText(getString(R.string.organiser,
                                partner.getName(), partner.getContactEmail()));
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(DetailsActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void showEvent(Event event) {
        String start = event.getStart();
        String end = event.getEnd();
        String when = start.substring(0, 10) + ", " + start.substring(11, 16)
                + " to " + end.substring(11, 16) + " (" + event.getRecurrence() + ")";

        String where = event.getVenueName() + "\n"
                + event.getAddress() + "\n"
                + event.getEircode();

        String price = event.isFree() ? "Free" : "Paid";
        String access = String.join("\n", event.getAccessibility());

        TextView titleText = findViewById(R.id.titleText);
        TextView categoryText = findViewById(R.id.categoryText);
        TextView whenText = findViewById(R.id.whenText);
        TextView whereText = findViewById(R.id.whereText);
        TextView infoText = findViewById(R.id.infoText);
        TextView accessText = findViewById(R.id.accessText);
        TextView descriptionText = findViewById(R.id.descriptionText);

        titleText.setText(event.getTitle());
        categoryText.setText(event.getCategory());
        whenText.setText(getString(R.string.when, when));
        whereText.setText(getString(R.string.where, where));
        infoText.setText(getString(R.string.info, event.getCapacity(), price));
        accessText.setText(getString(R.string.access, access));
        descriptionText.setText(event.getDescription());
    }
}
