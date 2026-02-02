package com.example.project3;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface EntriesDao {

    @Insert
    void insert(Entries entry);

    @Delete
    void delete(Entries entry);

    @Query("SELECT * FROM entries ORDER BY id DESC")
    List<Entries> getAllEntries();

}