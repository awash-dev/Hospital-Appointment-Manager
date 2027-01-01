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
import com.hospital.manager.model.Patient;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for registering a new patient in the hospital system.
 */
public class RegisterPatientActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etPatientId, etPatientName, etPatientPhone, etPatientAge,
            etPatientGender, etPatientHistory;
    private Button btnRegister, btnBack;
    private TextView tvResult;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_patient);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        etPatientId = findViewById(R.id.et_patient_id);
        etPatientName = findViewById(R.id.et_patient_name);
        etPatientPhone = findViewById(R.id.et_patient_phone);
        etPatientAge = findViewById(R.id.et_patient_age);
        etPatientGender = findViewById(R.id.et_patient_gender);
        etPatientHistory = findViewById(R.id.et_patient_history);
        btnRegister = findViewById(R.id.btn_register_patient_submit);
        btnBack = findViewById(R.id.btn_back_to_main);
        tvResult = findViewById(R.id.tv_register_patient_result);
    }

    private void setClickListeners() {
        btnRegister.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_register_patient_submit) {
            registerPatient();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void registerPatient() {
        try {
            String id = etPatientId.getText().toString().trim();
            String name = etPatientName.getText().toString().trim();
            String phone = etPatientPhone.getText().toString().trim();
            String ageStr = etPatientAge.getText().toString().trim();
            String gender = etPatientGender.getText().toString().trim();
            String history = etPatientHistory.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || phone.isEmpty()
                    || ageStr.isEmpty() || gender.isEmpty()) {
                tvResult.setText("Error: All required fields must be filled.");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException e) {
                tvResult.setText("Error: Invalid age. Please enter a whole number.");
                return;
            }

            Patient patient = new Patient(id, name, phone, age, gender, history);
            service.registerPatient(patient);
            tvResult.setText("Success: Patient " + name + " registered (ID: " + id + ")");
            Toast.makeText(this, "Patient registered successfully!", Toast.LENGTH_SHORT).show();
            clearFields();
        } catch (HospitalException e) {
            tvResult.setText("Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        etPatientId.setText("");
        etPatientName.setText("");
        etPatientPhone.setText("");
        etPatientAge.setText("");
        etPatientGender.setText("");
        etPatientHistory.setText("");
    }
}
