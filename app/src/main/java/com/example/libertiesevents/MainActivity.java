package com.example.libertiesevents;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        JSONArray events = EventData.loadEvents(this);
        ArrayList<String> rows = new ArrayList<>();
        try {
            for (int i = 0; i < events.length(); i++) {
                JSONObject event = events.getJSONObject(i);
                String title = event.getString("title");
                String start = event.getJSONObject("datetime").getString("start");
                String venue = event.getJSONObject("location").getString("venue_name");

                String date = start.substring(0, 10) + " at " + start.substring(11, 16);
                rows.add(title + "\n" + date + "\n" + venue);
            }
        } catch (JSONException e) {
            throw new IllegalStateException("Could not read event details", e);
        }

        ListView eventsList = findViewById(R.id.eventsList);
        eventsList.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows));
        eventsList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View row, int position, long id) {
                Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
                intent.putExtra("event", position);
                startActivity(intent);
            }
        });
    }
}
