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
 * Activity for cancelling an existing appointment.
 */
public class CancelAppointmentActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etAppointmentId;
    private Button btnCancel, btnBack;
    private TextView tvResult;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cancel_appointment);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        etAppointmentId = findViewById(R.id.et_appointment_id);
        btnCancel = findViewById(R.id.btn_cancel_appointment_submit);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvResult = findViewById(R.id.tv_cancel_result);
    }

    private void setClickListeners() {
        btnCancel.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_cancel_appointment_submit) {
            cancelAppointment();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void cancelAppointment() {
        try {
            String appointmentId = etAppointmentId.getText().toString().trim();
            if (appointmentId.isEmpty()) {
                tvResult.setText("Error: Appointment ID is required.");
                return;
            }

            service.cancelAppointment(appointmentId);
            tvResult.setText("Success: Appointment " + appointmentId + " cancelled!");
            Toast.makeText(this, "Appointment cancelled!", Toast.LENGTH_SHORT).show();
            etAppointmentId.setText("");
        } catch (HospitalException e) {
            tvResult.setText("Error: " + e.getMessage());
        }
    }
}
