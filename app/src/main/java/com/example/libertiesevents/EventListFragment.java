package com.example.libertiesevents;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class EventListFragment extends Fragment {
    private final ArrayList<DataSnapshot> allEvents = new ArrayList<>();
    private final ArrayList<String> rows = new ArrayList<>();
    private final ArrayList<String> eventIds = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private Spinner categorySpinner;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_event_list, container, false);

        ListView eventsList = view.findViewById(R.id.eventsList);
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, rows);
        eventsList.setAdapter(adapter);
        eventsList.setOnItemClickListener((parent, row, position, id) -> {
            Intent intent = new Intent(requireContext(), DetailsActivity.class);
            intent.putExtra("eventId", eventIds.get(position));
            startActivity(intent);
        });

        categorySpinner = view.findViewById(R.id.categorySpinner);
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                showEvents();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        FirebaseDatabase.getInstance().getReference("events").orderByChild("start")
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        allEvents.clear();
                        for (DataSnapshot child : snapshot.getChildren()) {
                            allEvents.add(child);
                        }
                        showEvents();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(getContext(), error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void showEvents() {
        String chosen = categorySpinner.getSelectedItem().toString();
        boolean showAll = categorySpinner.getSelectedItemPosition() == 0;

        rows.clear();
        eventIds.clear();
        for (DataSnapshot child : allEvents) {
            Event event = child.getValue(Event.class);
            if (showAll || event.getCategory().equals(chosen)) {
                String start = event.getStart();
                rows.add(event.getTitle() + "\n" + start.substring(0, 10) + " at " + start.substring(11, 16)
                        + "\n" + event.getVenueName());
                eventIds.add(child.getKey());
            }
        }
        adapter.notifyDataSetChanged();
    }
}
