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
 * Activity for rescheduling an existing appointment to a new schedule slot.
 */
public class RescheduleAppointmentActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etAppointmentId, etNewScheduleId;
    private Button btnReschedule, btnBack;
    private TextView tvResult;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reschedule_appointment);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        etAppointmentId = findViewById(R.id.et_appointment_id);
        etNewScheduleId = findViewById(R.id.et_new_schedule_id);
        btnReschedule = findViewById(R.id.btn_reschedule_appointment_submit);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvResult = findViewById(R.id.tv_reschedule_result);
    }

    private void setClickListeners() {
        btnReschedule.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_reschedule_appointment_submit) {
            rescheduleAppointment();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void rescheduleAppointment() {
        try {
            String appointmentId = etAppointmentId.getText().toString().trim();
            String newScheduleId = etNewScheduleId.getText().toString().trim();

            if (appointmentId.isEmpty() || newScheduleId.isEmpty()) {
                tvResult.setText("Error: Both fields are required.");
                return;
            }

            service.rescheduleAppointment(appointmentId, newScheduleId);
            tvResult.setText("Success: Appointment " + appointmentId + " rescheduled to "
                    + newScheduleId + "!");
            Toast.makeText(this, "Appointment rescheduled!", Toast.LENGTH_SHORT).show();
            clearFields();
        } catch (HospitalException e) {
            tvResult.setText("Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        etAppointmentId.setText("");
        etNewScheduleId.setText("");
    }
}
