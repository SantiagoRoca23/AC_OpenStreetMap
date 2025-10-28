package com.example.ac_openstreetmap;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements com.example.ac_openstreetmap.ui.MapFragment.OnMapTapListener, com.example.ac_openstreetmap.ui.FormFragment.OnSaveMarkerListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState == null) {
            FragmentManager fm = getSupportFragmentManager();
            FragmentTransaction ft = fm.beginTransaction();
            ft.replace(R.id.fragment_form_container, new com.example.ac_openstreetmap.ui.FormFragment());
            ft.replace(R.id.fragment_map_container, new com.example.ac_openstreetmap.ui.MapFragment());
            ft.commit();
        }
    }

    @Override
    public void onMapTapped(double lat, double lon) {
        Fragment f = getSupportFragmentManager().findFragmentById(R.id.fragment_form_container);
        if (f instanceof com.example.ac_openstreetmap.ui.FormFragment) {
            ((com.example.ac_openstreetmap.ui.FormFragment) f).setCoordinates(lat, lon);
        }
    }

    @Override
    public void onSaveMarker(double lat, double lon, String title, String description) {
        Fragment f = getSupportFragmentManager().findFragmentById(R.id.fragment_map_container);
        if (f instanceof com.example.ac_openstreetmap.ui.MapFragment) {
            ((com.example.ac_openstreetmap.ui.MapFragment) f).addMarker(lat, lon, title, description);
        }
    }
}