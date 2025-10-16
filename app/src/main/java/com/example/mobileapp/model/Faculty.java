package com.example.mobileapp.model;

public class Faculty {
    public int id;
    public String name;
    public String dean;

    // Constructor with all fields
    public Faculty(int id, String name, String dean) {
        this.id = id;
        this.name = name;
        this.dean = dean;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDean() {
        return dean;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDean(String dean) {
        this.dean = dean;
    }

    @Override
    public String toString() {
        return name + " (Dean: " + (dean != null ? dean : "N/A") + ")";
    }
}