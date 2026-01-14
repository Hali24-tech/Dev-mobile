package com.yourpackage.freelancetaskmanager.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.yourpackage.freelancetaskmanager.data.entities.TimeEntry;

import java.util.List;

@Dao
public interface TimeEntryDao {
    @Query("SELECT * FROM time_entries WHERE projectId = :projectId ORDER BY startTime DESC")
    LiveData<List<TimeEntry>> getTimeEntriesForProject(int projectId);

    @Query("SELECT * FROM time_entries WHERE taskId = :taskId ORDER BY startTime DESC")
    LiveData<List<TimeEntry>> getTimeEntriesForTask(int taskId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(TimeEntry timeEntry);

    @Update
    void update(TimeEntry timeEntry);

    @Delete
    void delete(TimeEntry timeEntry);
}
