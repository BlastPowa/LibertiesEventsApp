package com.example.libertiesevents;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class EventMapFragment extends Fragment implements OnMapReadyCallback, LocationListener {
    private final ArrayList<DataSnapshot> allEvents = new ArrayList<>();
    private GoogleMap map;
    private SwitchCompat nearMeSwitch;
    private Location myLocation;
    private LocationManager locationManager;

    private final ActivityResultLauncher<String[]> askPermission =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> findMe());

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_event_map, container, false);
        locationManager = (LocationManager) requireContext().getSystemService(Context.LOCATION_SERVICE);

        nearMeSwitch = view.findViewById(R.id.nearMeSwitch);
        nearMeSwitch.setOnCheckedChangeListener((button, isChecked) -> {
            if (isChecked && !hasLocationPermission()) {
                askPermission.launch(new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION});
            } else {
                findMe();
            }
        });

        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
        return view;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        map = googleMap;
        map.setOnInfoWindowClickListener(marker -> {
            Intent intent = new Intent(requireContext(), DetailsActivity.class);
            intent.putExtra("eventId", (String) marker.getTag());
            startActivity(intent);
        });

        FirebaseDatabase.getInstance().getReference("events").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot child : snapshot.getChildren()) {
                    allEvents.add(child);
                }
                showMarkers();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private boolean hasLocationPermission() {
        return requireContext().checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }

    private void findMe() {
        if (nearMeSwitch.isChecked() && hasLocationPermission()) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 50, this);
        } else {
            locationManager.removeUpdates(this);
            myLocation = null;
            nearMeSwitch.setChecked(false);
        }
        showMarkers();
    }

    @Override
    public void onLocationChanged(@NonNull Location location) {
        myLocation = location;
        showMarkers();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        locationManager.removeUpdates(this);
    }

    private void showMarkers() {
        if (map == null) {
            return;
        }
        map.clear();
        if (myLocation == null) {
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(53.3405, -6.2780), 11));
        } else {
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(myLocation.getLatitude(), myLocation.getLongitude()), 14));
        }
        for (DataSnapshot child : allEvents) {
            Event event = child.getValue(Event.class);
            float[] distance = new float[1];
            if (myLocation != null) {
                Location.distanceBetween(myLocation.getLatitude(), myLocation.getLongitude(),
                        event.getLat(), event.getLng(), distance);
            }
            if (distance[0] <= 1000) {
                Marker marker = map.addMarker(new MarkerOptions().position(new LatLng(event.getLat(), event.getLng())).title(event.getTitle()));
                marker.setTag(child.getKey());
            }
        }
    }
}
