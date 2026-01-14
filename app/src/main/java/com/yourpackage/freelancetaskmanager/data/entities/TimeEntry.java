package com.yourpackage.freelancetaskmanager.data.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import static androidx.room.ForeignKey.CASCADE;

@Entity(tableName = "time_entries", foreignKeys = {
        @ForeignKey(entity = Project.class, parentColumns = "id", childColumns = "projectId", onDelete = CASCADE),
        @ForeignKey(entity = Task.class, parentColumns = "id", childColumns = "taskId", onDelete = CASCADE)
}, indices = {
        @Index("projectId"),
        @Index("taskId")
})
public class TimeEntry {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String firestoreId;
    public int projectId;
    public Integer taskId; // Nullable, if tracking for project generally
    public long startTime;
    public long endTime;
    public long duration; // in milliseconds

    public TimeEntry() {
    }
}
