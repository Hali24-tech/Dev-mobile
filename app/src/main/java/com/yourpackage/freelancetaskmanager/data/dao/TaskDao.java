package com.yourpackage.freelancetaskmanager.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.yourpackage.freelancetaskmanager.data.entities.Task;

import java.util.List;

@Dao
public interface TaskDao {
    @Query("SELECT * FROM tasks WHERE projectId = :projectId ORDER BY deadline ASC")
    LiveData<List<Task>> getTasksForProject(int projectId);

    @Query("SELECT * FROM tasks WHERE projectId = :projectId")
    List<Task> getTasksForProjectSync(int projectId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Task task);

    @Update
    void update(Task task);

    @Delete
    void delete(Task task);
}
