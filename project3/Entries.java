package com.example.project3;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "entries")
public class Entries {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String planeModel;
    private String airline;
    private String destination;
    private String date;

    public Entries(String planeModel, String airline, String destination, String date) {
        this.planeModel = planeModel;
        this.airline = airline;
        this.destination = destination;
        this.date = date;
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public String getPlaneModel() {
        return planeModel;
    }

    public String getAirline() {
        return airline;
    }

    public String getDestination() {
        return destination;
    }

    public String getDate() {
        return date;
    }

    // SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setPlaneModel(String planeModel) {
        this.planeModel = planeModel;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

