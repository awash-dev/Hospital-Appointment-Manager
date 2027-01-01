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
 * Activity for booking a new appointment.
 */
public class BookAppointmentActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etAppointmentId, etPatientId, etDoctorId, etScheduleId;
    private Button btnBook, btnBack;
    private TextView tvResult;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_appointment);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        etAppointmentId = findViewById(R.id.et_appointment_id);
        etPatientId = findViewById(R.id.et_book_patient_id);
        etDoctorId = findViewById(R.id.et_book_doctor_id);
        etScheduleId = findViewById(R.id.et_book_schedule_id);
        btnBook = findViewById(R.id.btn_book_appointment_submit);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvResult = findViewById(R.id.tv_book_result);
    }

    private void setClickListeners() {
        btnBook.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_book_appointment_submit) {
            bookAppointment();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void bookAppointment() {
        try {
            String appointmentId = etAppointmentId.getText().toString().trim();
            String patientId = etPatientId.getText().toString().trim();
            String doctorId = etDoctorId.getText().toString().trim();
            String scheduleId = etScheduleId.getText().toString().trim();

            if (appointmentId.isEmpty() || patientId.isEmpty()
                    || doctorId.isEmpty() || scheduleId.isEmpty()) {
                tvResult.setText("Error: All fields are required.");
                return;
            }

            service.bookAppointment(appointmentId, patientId, doctorId, scheduleId);
            tvResult.setText("Success: Appointment " + appointmentId + " booked!");
            Toast.makeText(this, "Appointment booked successfully!", Toast.LENGTH_SHORT).show();
            clearFields();
        } catch (HospitalException e) {
            tvResult.setText("Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        etAppointmentId.setText("");
        etPatientId.setText("");
        etDoctorId.setText("");
        etScheduleId.setText("");
    }
}
