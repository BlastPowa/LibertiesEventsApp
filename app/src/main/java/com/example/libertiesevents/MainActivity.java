package com.example.libertiesevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button listButton = findViewById(R.id.listButton);
        listButton.setOnClickListener(view -> showScreen(new EventListFragment()));

        Button mapButton = findViewById(R.id.mapButton);
        mapButton.setOnClickListener(view -> showScreen(new EventMapFragment()));

        Button logoutButton = findViewById(R.id.logoutButton);
        logoutButton.setOnClickListener(view -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        Button addEventButton = findViewById(R.id.addEventButton);
        addEventButton.setOnClickListener(view -> startActivity(new Intent(this, AddEventActivity.class)));
        User.showIfAdmin(addEventButton);

        if (savedInstanceState == null) {
            showScreen(new EventListFragment());
        }
    }

    private void showScreen(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.screen, fragment).commit();
    }
}
