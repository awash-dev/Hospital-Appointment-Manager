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
import com.hospital.manager.model.Patient;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for viewing all registered patients.
 */
public class ViewAllPatientsActivity extends AppCompatActivity implements View.OnClickListener {

    private ListView lvPatients;
    private Button btnBack;
    private TextView tvEmptyMessage;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_patients);

        service = new HospitalService();
        initViews();
        setClickListeners();
        loadPatients();
    }

    private void initViews() {
        lvPatients = findViewById(R.id.lv_patients);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvEmptyMessage = findViewById(R.id.tv_patients_empty);
    }

    private void setClickListeners() {
        btnBack.setOnClickListener(this);
    }

    private void loadPatients() {
        try {
            Patient[] patients = service.getAllPatients();
            if (patients.length == 0) {
                tvEmptyMessage.setVisibility(View.VISIBLE);
                lvPatients.setVisibility(View.GONE);
                return;
            }
            tvEmptyMessage.setVisibility(View.GONE);
            lvPatients.setVisibility(View.VISIBLE);

            String[] items = new String[patients.length];
            for (int i = 0; i < patients.length; i++) {
                Patient p = patients[i];
                items[i] = p.getId() + " - " + p.getName() + " (Age: " + p.getAge()
                        + ", " + p.getGender() + ")";
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, items);
            lvPatients.setAdapter(adapter);
        } catch (Exception e) {
            tvEmptyMessage.setText("Error loading patients: " + e.getMessage());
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
