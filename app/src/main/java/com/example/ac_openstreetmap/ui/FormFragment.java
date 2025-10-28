package com.example.ac_openstreetmap.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.ac_openstreetmap.R;

public class FormFragment extends Fragment {

    public interface OnSaveMarkerListener {
        void onSaveMarker(double lat, double lon, String title, String description);
    }

    private EditText latField;
    private EditText lonField;
    private EditText titleField;
    private EditText descriptionField;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_form, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        latField = view.findViewById(R.id.input_lat);
        lonField = view.findViewById(R.id.input_lon);
        titleField = view.findViewById(R.id.input_title);
        descriptionField = view.findViewById(R.id.input_description);
        Button saveButton = view.findViewById(R.id.button_save);

        saveButton.setOnClickListener(v -> {
            double lat = parseDouble(latField.getText().toString());
            double lon = parseDouble(lonField.getText().toString());
            String title = titleField.getText().toString();
            String description = descriptionField.getText().toString();
            if (getActivity() instanceof OnSaveMarkerListener) {
                ((OnSaveMarkerListener) getActivity()).onSaveMarker(lat, lon, title, description);
            }
        });
    }

    public void setCoordinates(double lat, double lon) {
        if (latField != null) latField.setText(String.valueOf(lat));
        if (lonField != null) lonField.setText(String.valueOf(lon));
    }

    private double parseDouble(String s) {
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }
}


