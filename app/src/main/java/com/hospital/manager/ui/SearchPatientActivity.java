package com.hospital.manager.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.hospital.manager.R;
import com.hospital.manager.exception.HospitalException;
import com.hospital.manager.model.Patient;
import com.hospital.manager.service.HospitalService;

/**
 * Activity for searching patients by ID or by name.
 */
public class SearchPatientActivity extends AppCompatActivity implements View.OnClickListener {

    private RadioGroup rgSearchType;
    private EditText etSearchKeyword;
    private Button btnSearch, btnBack;
    private ListView lvResults;
    private TextView tvResultMessage;

    private HospitalService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_patient);

        service = new HospitalService();
        initViews();
        setClickListeners();
    }

    private void initViews() {
        rgSearchType = findViewById(R.id.rg_search_type);
        etSearchKeyword = findViewById(R.id.et_search_keyword);
        btnSearch = findViewById(R.id.btn_search_patient);
        btnBack = findViewById(R.id.btn_back_to_main);
        lvResults = findViewById(R.id.lv_search_results);
        tvResultMessage = findViewById(R.id.tv_search_result_message);
    }

    private void setClickListeners() {
        btnSearch.setOnClickListener(this);
        btnBack.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_search_patient) {
            searchPatients();
        } else if (v.getId() == R.id.btn_back_to_main) {
            finish();
        }
    }

    private void searchPatients() {
        String keyword = etSearchKeyword.getText().toString().trim();
        if (keyword.isEmpty()) {
            tvResultMessage.setText("Error: Please enter a search keyword.");
            return;
        }

        int checkedId = rgSearchType.getCheckedRadioButtonId();
        try {
            if (checkedId == R.id.rb_search_by_id) {
                Patient p = service.searchPatientById(keyword);
                showSingleResult(p);
            } else {
                Patient[] results = service.searchPatientByName(keyword);
                showMultipleResults(results);
            }
        } catch (HospitalException e) {
            tvResultMessage.setText("Error: " + e.getMessage());
            lvResults.setAdapter(null);
        }
    }

    private void showSingleResult(Patient p) {
        lvResults.setVisibility(View.VISIBLE);
        String[] items = {p.getId() + " - " + p.getName() + " (Age: " + p.getAge()
                + ", " + p.getGender() + ")"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, items);
        lvResults.setAdapter(adapter);
        tvResultMessage.setText("Found 1 matching patient.");
    }

    private void showMultipleResults(Patient[] results) {
        if (results.length == 0) {
            lvResults.setAdapter(null);
            tvResultMessage.setText("No matching patients found.");
            return;
        }
        lvResults.setVisibility(View.VISIBLE);
        String[] items = new String[results.length];
        for (int i = 0; i < results.length; i++) {
            Patient p = results[i];
            items[i] = p.getId() + " - " + p.getName() + " (Age: " + p.getAge()
                    + ", " + p.getGender() + ")";
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, items);
        lvResults.setAdapter(adapter);
        tvResultMessage.setText("Found " + results.length + " matching patient(s).");
        Toast.makeText(this, "Search completed!", Toast.LENGTH_SHORT).show();
    }
}
