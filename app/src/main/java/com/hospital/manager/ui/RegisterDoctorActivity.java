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
import com.hospital.manager.model.Doctor;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for registering a new doctor in the hospital system.
 */
public class RegisterDoctorActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etDoctorId, etDoctorName, etDoctorPhone,
            etDoctorSpecialization, etDoctorQualification, etDoctorExperience;
    private Button btnRegister, btnBack;
    private TextView tvResult;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_doctor);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        etDoctorId = findViewById(R.id.et_doctor_id);
        etDoctorName = findViewById(R.id.et_doctor_name);
        etDoctorPhone = findViewById(R.id.et_doctor_phone);
        etDoctorSpecialization = findViewById(R.id.et_doctor_specialization);
        etDoctorQualification = findViewById(R.id.et_doctor_qualification);
        etDoctorExperience = findViewById(R.id.et_doctor_experience);
        btnRegister = findViewById(R.id.btn_register_doctor_submit);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvResult = findViewById(R.id.tv_register_doctor_result);
    }

    private void setClickListeners() {
        btnRegister.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_register_doctor_submit) {
            registerDoctor();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void registerDoctor() {
        try {
            String id = etDoctorId.getText().toString().trim();
            String name = etDoctorName.getText().toString().trim();
            String phone = etDoctorPhone.getText().toString().trim();
            String spec = etDoctorSpecialization.getText().toString().trim();
            String qual = etDoctorQualification.getText().toString().trim();
            String expStr = etDoctorExperience.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || phone.isEmpty()
                    || spec.isEmpty() || qual.isEmpty() || expStr.isEmpty()) {
                tvResult.setText("Error: All required fields must be filled.");
                return;
            }

            int exp;
            try {
                exp = Integer.parseInt(expStr);
            } catch (NumberFormatException e) {
                tvResult.setText("Error: Invalid experience. Please enter a whole number.");
                return;
            }

            Doctor doctor = new Doctor(id, name, phone, spec, qual, exp);
            service.registerDoctor(doctor);
            tvResult.setText("Success: Doctor " + name + " registered (ID: " + id + ")");
            Toast.makeText(this, "Doctor registered successfully!", Toast.LENGTH_SHORT).show();
            clearFields();
        } catch (HospitalException e) {
            tvResult.setText("Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        etDoctorId.setText("");
        etDoctorName.setText("");
        etDoctorPhone.setText("");
        etDoctorSpecialization.setText("");
        etDoctorQualification.setText("");
        etDoctorExperience.setText("");
    }
}
