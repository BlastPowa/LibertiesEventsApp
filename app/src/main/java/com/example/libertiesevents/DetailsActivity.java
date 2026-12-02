package com.example.libertiesevents;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        int position = getIntent().getIntExtra("event", 0);
        try {
            JSONObject event = EventData.loadEvents(this).getJSONObject(position);
            showEvent(event);
        } catch (JSONException e) {
            throw new IllegalStateException("Could not read event details", e);
        }
    }

    private void showEvent(JSONObject event) throws JSONException {
        JSONObject datetime = event.getJSONObject("datetime");
        JSONObject location = event.getJSONObject("location");
        JSONObject partner = event.getJSONObject("partner_organization");

        String start = datetime.getString("start");
        String end = datetime.getString("end");
        String when = start.substring(0, 10) + ", " + start.substring(11, 16)
                + " to " + end.substring(11, 16) + " (" + datetime.getString("recurrence") + ")";

        String where = location.getString("venue_name") + "\n"
                + location.getString("address") + "\n"
                + location.getString("eircode");

        String price = event.getBoolean("is_free") ? "Free" : "Paid";

        JSONArray accessibility = event.getJSONArray("accessibility");
        StringBuilder access = new StringBuilder();
        for (int i = 0; i < accessibility.length(); i++) {
            access.append(accessibility.getString(i)).append("\n");
        }

        TextView titleText = findViewById(R.id.titleText);
        TextView categoryText = findViewById(R.id.categoryText);
        TextView whenText = findViewById(R.id.whenText);
        TextView whereText = findViewById(R.id.whereText);
        TextView organiserText = findViewById(R.id.organiserText);
        TextView infoText = findViewById(R.id.infoText);
        TextView accessText = findViewById(R.id.accessText);
        TextView descriptionText = findViewById(R.id.descriptionText);

        titleText.setText(event.getString("title"));
        categoryText.setText(event.getString("category"));
        whenText.setText(getString(R.string.when, when));
        whereText.setText(getString(R.string.where, where));
        organiserText.setText(getString(R.string.organiser,
                partner.getString("name"), partner.getString("contact_email")));
        infoText.setText(getString(R.string.info, event.getInt("capacity"), price));
        accessText.setText(getString(R.string.access, access.toString().trim()));
        descriptionText.setText(event.getString("description"));
    }
}
