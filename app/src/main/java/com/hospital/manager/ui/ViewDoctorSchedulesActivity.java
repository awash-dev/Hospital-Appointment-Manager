package com.hospital.manager.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.hospital.manager.R;
import com.hospital.manager.exception.HospitalException;
import com.hospital.manager.model.Schedule;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for viewing schedules assigned to a specific doctor.
 */
public class ViewDoctorSchedulesActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etDoctorId;
    private Button btnView, btnBack;
    private ListView lvSchedules;
    private TextView tvResultMessage;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_doctor_schedules);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        etDoctorId = findViewById(R.id.et_doctor_id);
        btnView = findViewById(R.id.btn_view_schedules);
        btnBack = findViewById(R.id.btn_back_to_main);
        lvSchedules = findViewById(R.id.lv_schedules);
        tvResultMessage = findViewById(R.id.tv_result_message);
    }

    private void setClickListeners() {
        btnView.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_view_schedules) {
            viewSchedules();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void viewSchedules() {
        String doctorId = etDoctorId.getText().toString().trim();
        if (doctorId.isEmpty()) {
            tvResultMessage.setText("Error: Please enter a doctor ID.");
            return;
        }

        try {
            Schedule[] schedules = service.getSchedulesByDoctor(doctorId);
            if (schedules.length == 0) {
                lvSchedules.setAdapter(null);
                tvResultMessage.setText("No schedules found for this doctor.");
                return;
            }
            String[] items = new String[schedules.length];
            for (int i = 0; i < schedules.length; i++) {
                Schedule s = schedules[i];
                items[i] = s.getScheduleId() + " - " + s.getDate() + " " + s.getStartTime()
                        + "-" + s.getEndTime() + " (" + (s.isAvailable() ? "Available" : "Booked") + ")";
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, items);
            lvSchedules.setAdapter(adapter);
            tvResultMessage.setText("Found " + schedules.length + " schedule(s).");
            Toast.makeText(this, "Schedules loaded!", Toast.LENGTH_SHORT).show();
        } catch (HospitalException e) {
            tvResultMessage.setText("Error: " + e.getMessage());
            lvSchedules.setAdapter(null);
        }
    }
}
