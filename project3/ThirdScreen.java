package com.example.project3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ThirdScreen extends AppCompatActivity {

    RecyclerView recyclerView;
    EntriesAdapter adapter;
    List<Entries> entriesList = new ArrayList<>();

    EntriesDatabase db;
    EntriesDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third_screen);

        recyclerView = findViewById(R.id.recycleViewScreen3);
        Button addButton = findViewById(R.id.addButton);
        Button delButton = findViewById(R.id.delButton);
        Button backButton=findViewById(R.id.backToInfoScreenButton);

        //room database
        db = EntriesDatabase.getDatabase(this);
        dao = db.entriesDao();

        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(ThirdScreen.this, AddEntryActivity.class);
            startActivity(intent);
        });

        // Delete button → remove most recent entry
        delButton.setOnClickListener(v -> {
            if (!entriesList.isEmpty()) {
                dao.delete(entriesList.get(0));   // delete newest entry
                loadEntries();
            }
        });

        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(ThirdScreen.this, infoScreen.class);
            startActivity(intent);
        });

        // Load the saved entries the first time screen opens
        loadEntries();
    }

    // Reload entries whenever we return to this screen
    @Override
    protected void onResume() {
        super.onResume();
        loadEntries();
    }

    // Load data from Room into RecyclerView
    private void loadEntries() {
        entriesList = dao.getAllEntries();

        adapter = new EntriesAdapter(entriesList);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
