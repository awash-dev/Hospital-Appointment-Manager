package com.hospital.manager.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.hospital.manager.R;
import com.hospital.manager.exception.HospitalException;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for adding a new doctor schedule slot.
 */
public class AddScheduleActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etScheduleId, etDoctorId, etDate, etStartTime, etEndTime;
    private Button btnAdd, btnBack;
    private TextView tvResult;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_schedule);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        etScheduleId = findViewById(R.id.et_schedule_id);
        etDoctorId = findViewById(R.id.et_schedule_doctor_id);
        etDate = findViewById(R.id.et_schedule_date);
        etStartTime = findViewById(R.id.et_schedule_start_time);
        etEndTime = findViewById(R.id.et_schedule_end_time);
        btnAdd = findViewById(R.id.btn_add_schedule_submit);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvResult = findViewById(R.id.tv_add_schedule_result);
    }

    private void setClickListeners() {
        btnAdd.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_add_schedule_submit) {
            addSchedule();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void addSchedule() {
        try {
            String scheduleId = etScheduleId.getText().toString().trim();
            String doctorId = etDoctorId.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String startTime = etStartTime.getText().toString().trim();
            String endTime = etEndTime.getText().toString().trim();

            if (scheduleId.isEmpty() || doctorId.isEmpty() || date.isEmpty()
                    || startTime.isEmpty() || endTime.isEmpty()) {
                tvResult.setText("Error: All fields are required.");
                return;
            }

            service.addDoctorSchedule(scheduleId, doctorId, date, startTime, endTime);
            tvResult.setText("Success: Schedule " + scheduleId + " added for Dr. " + doctorId);
            Toast.makeText(this, "Schedule added successfully!", Toast.LENGTH_SHORT).show();
            clearFields();
        } catch (HospitalException e) {
            tvResult.setText("Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        etScheduleId.setText("");
        etDoctorId.setText("");
        etDate.setText("");
        etStartTime.setText("");
        etEndTime.setText("");
    }
}
