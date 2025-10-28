package com.example.ac_openstreetmap.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import com.example.ac_openstreetmap.R;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Overlay;
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider;
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay;

import java.util.ArrayList;
import java.util.List;

public class MapFragment extends Fragment {

    public interface OnMapTapListener {
        void onMapTapped(double lat, double lon);
    }

    private MapView mapView;
    private final List<Marker> markers = new ArrayList<>();
    private MyLocationNewOverlay myLocationOverlay;
    private ActivityResultLauncher<String[]> locationPermissionLauncher;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Context ctx = inflater.getContext();
        Configuration.getInstance().load(ctx, androidx.preference.PreferenceManager.getDefaultSharedPreferences(ctx));
        View root = inflater.inflate(R.layout.fragment_map, container, false);
        mapView = root.findViewById(R.id.map);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.getController().setZoom(15.0);
        // Santa Cruz de la Sierra, Bolivia
        mapView.getController().setCenter(new GeoPoint(-17.7833, -63.1821));

        mapView.getOverlayManager().add(new Overlay() {
            @Override
            public void draw(android.graphics.Canvas c, MapView osmv, boolean shadow) { }

            @Override
            public boolean onSingleTapConfirmed(android.view.MotionEvent e, MapView map) {
                GeoPoint p = (GeoPoint) map.getProjection().fromPixels((int) e.getX(), (int) e.getY());
                if (getActivity() instanceof OnMapTapListener) {
                    ((OnMapTapListener) getActivity()).onMapTapped(p.getLatitude(), p.getLongitude());
                }
                return true;
            }
        });

        // Init launcher para permisos de ubicación
        if (locationPermissionLauncher == null) {
            locationPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> moveToMyLocation());
        }

        View fab = root.findViewById(R.id.fab_my_location);
        fab.setOnClickListener(v -> ensureLocationPermissionAndMove());

        return root;
    }

    public void addMarker(double lat, double lon, String title, String description) {
        if (mapView == null) return;
        Marker marker = new Marker(mapView);
        marker.setPosition(new GeoPoint(lat, lon));
        marker.setTitle(title);
        marker.setSubDescription(description);
        marker.setOnMarkerClickListener((m, map) -> {
            m.showInfoWindow();
            return true;
        });
        markers.add(marker);
        mapView.getOverlays().add(marker);
        mapView.invalidate();
    }

    private void ensureLocationPermissionAndMove() {
        String[] perms = new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION};
        boolean hasFine = androidx.core.content.ContextCompat.checkSelfPermission(requireContext(), android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED;
        boolean hasCoarse = androidx.core.content.ContextCompat.checkSelfPermission(requireContext(), android.Manifest.permission.ACCESS_COARSE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED;
        if (!hasFine && !hasCoarse) {
            locationPermissionLauncher.launch(perms);
        } else {
            moveToMyLocation();
        }
    }

    private void moveToMyLocation() {
        if (mapView == null) return;
        if (myLocationOverlay == null) {
            myLocationOverlay = new MyLocationNewOverlay(new GpsMyLocationProvider(requireContext()), mapView);
            myLocationOverlay.enableMyLocation();
            mapView.getOverlays().add(myLocationOverlay);
        }
        android.location.Location loc = myLocationOverlay.getLastFix();
        if (loc != null) {
            GeoPoint me = new GeoPoint(loc.getLatitude(), loc.getLongitude());
            mapView.getController().animateTo(me);
        }
    }
}


