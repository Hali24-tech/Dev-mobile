package com.yourpackage.freelancetaskmanager.data.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import static androidx.room.ForeignKey.CASCADE;

@Entity(tableName = "tasks",
        foreignKeys = @ForeignKey(entity = Project.class,
                                  parentColumns = "id",
                                  childColumns = "projectId",
                                  onDelete = CASCADE),
        indices = {@Index("projectId")})
public class Task {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String firestoreId;
    public int projectId; // Local Foreign Key
    public String title;
    public String description;
    public String status; // "TODO", "IN_PROGRESS", "DONE"
    public long deadline;

    public Task() {}
}
