package com.example.project3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddEntryActivity extends AppCompatActivity {

    EditText planeInput, airlineInput, destInput, dateInput;
    Button btnSave;

    EntriesDatabase db;
    EntriesDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_entry);

        planeInput = findViewById(R.id.inputPlaneModel);
        airlineInput = findViewById(R.id.inputAirline);
        destInput = findViewById(R.id.inputDestination);
        dateInput = findViewById(R.id.inputDate);
        btnSave = findViewById(R.id.btnSave);

        db = EntriesDatabase.getDatabase(this);
        dao = db.entriesDao();

        btnSave.setOnClickListener(v -> saveEntry());
    }

    private void saveEntry() {
        String plane = planeInput.getText().toString();
        String airline = airlineInput.getText().toString();
        String dest = destInput.getText().toString();
        String date = dateInput.getText().toString();
        Entries entry = new Entries(plane, airline, dest, date);
        dao.insert(entry);
        finish(); // return to Screen 3
    }
}
