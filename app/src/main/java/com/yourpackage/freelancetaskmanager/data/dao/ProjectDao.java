package com.yourpackage.freelancetaskmanager.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.yourpackage.freelancetaskmanager.data.entities.Project;

import java.util.List;

@Dao
public interface ProjectDao {
    @Query("SELECT * FROM projects WHERE userId = :userId ORDER BY createdAt DESC")
    LiveData<List<Project>> getProjectsForUser(String userId);

    @Query("SELECT * FROM projects WHERE userId = :userId ORDER BY deadline ASC")
    LiveData<List<Project>> getProjectsForUserSortedByDeadline(String userId);

    @Query("SELECT * FROM projects WHERE userId = :userId ORDER BY name ASC")
    LiveData<List<Project>> getProjectsForUserSortedByName(String userId);

    @Query("SELECT * FROM projects WHERE id = :projectId")
    LiveData<Project> getProjectById(int projectId);

    @Query("SELECT * FROM projects WHERE userId = :userId")
    List<Project> getProjectsForUserSync(String userId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Project project);

    @Update
    void update(Project project);

    @Delete
    void delete(Project project);
}
