package com.yourpackage.freelancetaskmanager.data.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "projects")
public class Project {
    @PrimaryKey(autoGenerate = true)
    public int id; // Local ID

    public String firestoreId; // Cloud ID
    public String userId; // Foreign Key to User
    public String name;
    public String client;
    public String description;
    public double budget;
    public long deadline;
    public long createdAt;

    public Project() {
        // Default constructor
    }
}
