package com.hospital.manager.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.hospital.manager.R;

/**
 * Main entry point for the Hospital Appointment Manager Android application.
 * <p>
 * Provides a menu-driven interface connecting all HospitalService operations.
 * Each menu option launches a dedicated Activity for that function.
 */
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnRegisterPatient;
    private Button btnRegisterDoctor;
    private Button btnAddSchedule;
    private Button btnViewAllPatients;
    private Button btnViewAllDoctors;
    private Button btnSearchPatient;
    private Button btnSearchDoctor;
    private Button btnViewDoctorSchedules;
    private Button btnBookAppointment;
    private Button btnCancelAppointment;
    private Button btnRescheduleAppointment;
    private Button btnViewAllAppointments;
    private Button btnSearchAppointment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setClickListeners();
    }

    private void initViews() {
        btnRegisterPatient = findViewById(R.id.btn_register_patient);
        btnRegisterDoctor = findViewById(R.id.btn_register_doctor);
        btnAddSchedule = findViewById(R.id.btn_add_schedule);
        btnViewAllPatients = findViewById(R.id.btn_view_all_patients);
        btnViewAllDoctors = findViewById(R.id.btn_view_all_doctors);
        btnSearchPatient = findViewById(R.id.btn_search_patient);
        btnSearchDoctor = findViewById(R.id.btn_search_doctor);
        btnViewDoctorSchedules = findViewById(R.id.btn_view_doctor_schedules);
        btnBookAppointment = findViewById(R.id.btn_book_appointment);
        btnCancelAppointment = findViewById(R.id.btn_cancel_appointment);
        btnRescheduleAppointment = findViewById(R.id.btn_reschedule_appointment);
        btnViewAllAppointments = findViewById(R.id.btn_view_all_appointments);
        btnSearchAppointment = findViewById(R.id.btn_search_appointment);
    }

    private void setClickListeners() {
        btnRegisterPatient.setOnClickListener(this);
        btnRegisterDoctor.setOnClickListener(this);
        btnAddSchedule.setOnClickListener(this);
        btnViewAllPatients.setOnClickListener(this);
        btnViewAllDoctors.setOnClickListener(this);
        btnSearchPatient.setOnClickListener(this);
        btnSearchDoctor.setOnClickListener(this);
        btnViewDoctorSchedules.setOnClickListener(this);
        btnBookAppointment.setOnClickListener(this);
        btnCancelAppointment.setOnClickListener(this);
        btnRescheduleAppointment.setOnClickListener(this);
        btnViewAllAppointments.setOnClickListener(this);
        btnSearchAppointment.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btn_register_patient) {
            startActivity(new Intent(this, RegisterPatientActivity.class));
        } else if (id == R.id.btn_register_doctor) {
            startActivity(new Intent(this, RegisterDoctorActivity.class));
        } else if (id == R.id.btn_add_schedule) {
            startActivity(new Intent(this, AddScheduleActivity.class));
        } else if (id == R.id.btn_view_all_patients) {
            startActivity(new Intent(this, ViewAllPatientsActivity.class));
        } else if (id == R.id.btn_view_all_doctors) {
            startActivity(new Intent(this, ViewAllDoctorsActivity.class));
        } else if (id == R.id.btn_search_patient) {
            startActivity(new Intent(this, SearchPatientActivity.class));
        } else if (id == R.id.btn_search_doctor) {
            startActivity(new Intent(this, SearchDoctorActivity.class));
        } else if (id == R.id.btn_view_doctor_schedules) {
            startActivity(new Intent(this, ViewDoctorSchedulesActivity.class));
        } else if (id == R.id.btn_book_appointment) {
            startActivity(new Intent(this, BookAppointmentActivity.class));
        } else if (id == R.id.btn_cancel_appointment) {
            startActivity(new Intent(this, CancelAppointmentActivity.class));
        } else if (id == R.id.btn_reschedule_appointment) {
            startActivity(new Intent(this, RescheduleAppointmentActivity.class));
        } else if (id == R.id.btn_view_all_appointments) {
            startActivity(new Intent(this, ViewAllAppointmentsActivity.class));
        } else if (id == R.id.btn_search_appointment) {
            startActivity(new Intent(this, SearchAppointmentActivity.class));
        }
    }
}
