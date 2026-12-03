package com.example.libertiesevents;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private final ArrayList<Event> allEvents = new ArrayList<>();
    private final ArrayList<String> allIds = new ArrayList<>();
    private final ArrayList<String> rows = new ArrayList<>();
    private final ArrayList<String> eventIds = new ArrayList<>();
    private final ArrayList<String> categories = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private ArrayAdapter<String> categoryAdapter;
    private Spinner categorySpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView eventsList = findViewById(R.id.eventsList);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows);
        eventsList.setAdapter(adapter);
        eventsList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View row, int position, long id) {
                Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
                intent.putExtra("eventId", eventIds.get(position));
                startActivity(intent);
            }
        });

        categorySpinner = findViewById(R.id.categorySpinner);
        categoryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        categorySpinner.setAdapter(categoryAdapter);
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                showEvents();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        Button logoutButton = findViewById(R.id.logoutButton);
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
                finish();
            }
        });

        Button addEventButton = findViewById(R.id.addEventButton);
        addEventButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, AddEventActivity.class));
            }
        });

        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        FirebaseDatabase.getInstance().getReference("users").child(uid).child("role")
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if ("admin".equals(snapshot.getValue(String.class))) {
                            addEventButton.setVisibility(View.VISIBLE);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });

        FirebaseDatabase.getInstance().getReference("events").orderByChild("start")
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        allEvents.clear();
                        allIds.clear();
                        categories.clear();
                        categories.add(getString(R.string.all_categories));
                        for (DataSnapshot child : snapshot.getChildren()) {
                            Event event = child.getValue(Event.class);
                            allEvents.add(event);
                            allIds.add(child.getKey());
                            if (!categories.contains(event.getCategory())) {
                                categories.add(event.getCategory());
                            }
                        }
                        categoryAdapter.notifyDataSetChanged();
                        showEvents();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void showEvents() {
        String chosen = (String) categorySpinner.getSelectedItem();
        boolean showAll = chosen == null || chosen.equals(getString(R.string.all_categories));

        rows.clear();
        eventIds.clear();
        for (int i = 0; i < allEvents.size(); i++) {
            Event event = allEvents.get(i);
            if (showAll || event.getCategory().equals(chosen)) {
                String start = event.getStart();
                String date = start.substring(0, 10) + " at " + start.substring(11, 16);
                rows.add(event.getTitle() + "\n" + date + "\n" + event.getVenueName());
                eventIds.add(allIds.get(i));
            }
        }
        adapter.notifyDataSetChanged();
    }
}
