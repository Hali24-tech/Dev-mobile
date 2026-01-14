package com.yourpackage.freelancetaskmanager.data.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import static androidx.room.ForeignKey.CASCADE;

@Entity(tableName = "payments", foreignKeys = @ForeignKey(entity = Project.class, parentColumns = "id", childColumns = "projectId", onDelete = CASCADE), indices = {
        @Index("projectId") })
public class Payment {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String firestoreId;
    public int projectId;
    public double amount;
    public long date;

    public Payment() {
    }
}
