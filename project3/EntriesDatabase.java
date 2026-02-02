package com.example.project3;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Entries.class}, version = 1)
public abstract class EntriesDatabase extends RoomDatabase {

    private static EntriesDatabase instance;

    public abstract EntriesDao entriesDao();

    public static synchronized EntriesDatabase getDatabase(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            EntriesDatabase.class,
                            "entries_database"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}

