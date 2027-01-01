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
import com.hospital.manager.model.Appointment;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for viewing all booked appointments.
 */
public class ViewAllAppointmentsActivity extends AppCompatActivity implements View.OnClickListener {

    private ListView lvAppointments;
    private Button btnBack;
    private TextView tvEmptyMessage;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_appointments);

        service = new HospitalService();
        initViews();
        setClickListeners();
        loadAppointments();
    }

    private void initViews() {
        lvAppointments = findViewById(R.id.lv_appointments);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvEmptyMessage = findViewById(R.id.tv_appointments_empty);
    }

    private void setClickListeners() {
        btnBack.setOnClickListener(this);
    }

    private void loadAppointments() {
        try {
            Appointment[] appointments = service.getAllAppointments();
            if (appointments.length == 0) {
                tvEmptyMessage.setVisibility(View.VISIBLE);
                lvAppointments.setVisibility(View.GONE);
                return;
            }
            tvEmptyMessage.setVisibility(View.GONE);
            lvAppointments.setVisibility(View.VISIBLE);

            String[] items = new String[appointments.length];
            for (int i = 0; i < appointments.length; i++) {
                Appointment a = appointments[i];
                items[i] = a.getAppointmentId() + " - " + a.getStatus() + ": "
                        + (a.getPatient() != null ? a.getPatient().getName() : "N/A")
                        + " with Dr. " + (a.getDoctor() != null ? a.getDoctor().getName() : "N/A");
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, items);
            lvAppointments.setAdapter(adapter);
        } catch (Exception e) {
            tvEmptyMessage.setText("Error loading appointments: " + e.getMessage());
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
