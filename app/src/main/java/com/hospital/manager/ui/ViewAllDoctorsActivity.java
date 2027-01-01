package com.hospital.manager.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.hospital.manager.R;
import com.hospital.manager.exception.HospitalException;
import com.hospital.manager.model.Doctor;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for viewing all registered doctors.
 */
public class ViewAllDoctorsActivity extends AppCompatActivity implements View.OnClickListener {

    private ListView lvDoctors;
    private Button btnBack;
    private TextView tvEmptyMessage;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_doctors);

        service = new HospitalService();
        initViews();
        setClickListeners();
        loadDoctors();
    }

    private void initViews() {
        lvDoctors = findViewById(R.id.lv_doctors);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvEmptyMessage = findViewById(R.id.tv_doctors_empty);
    }

    private void setClickListeners() {
        btnBack.setOnClickListener(this);
    }

    private void loadDoctors() {
        try {
            Doctor[] doctors = service.getAllDoctors();
            if (doctors.length == 0) {
                tvEmptyMessage.setVisibility(View.VISIBLE);
                lvDoctors.setVisibility(View.GONE);
                return;
            }
            tvEmptyMessage.setVisibility(View.GONE);
            lvDoctors.setVisibility(View.VISIBLE);

            String[] items = new String[doctors.length];
            for (int i = 0; i < doctors.length; i++) {
                Doctor d = doctors[i];
                items[i] = d.getId() + " - " + d.getName() + " (" + d.getSpecialization() + ")";
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, items);
            lvDoctors.setAdapter(adapter);
        } catch (Exception e) {
            tvEmptyMessage.setText("Error loading doctors: " + e.getMessage());
            tvEmptyMessage.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }
}
