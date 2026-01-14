package com.yourpackage.freelancetaskmanager.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.yourpackage.freelancetaskmanager.data.entities.Payment;
import com.yourpackage.freelancetaskmanager.data.entities.Project;
import com.yourpackage.freelancetaskmanager.data.entities.Task;
import com.yourpackage.freelancetaskmanager.data.entities.TimeEntry;
import com.yourpackage.freelancetaskmanager.data.repository.ProjectRepository;

import java.util.List;

public class ProjectViewModel extends AndroidViewModel {

    private final ProjectRepository repository;

    public ProjectViewModel(@NonNull Application application) {
        super(application);
        repository = new ProjectRepository(application);
    }

    // Projects
    public LiveData<List<Project>> getProjectsForUser(String userId) {
        return repository.getProjectsForUser(userId);
    }

    public LiveData<List<Project>> getProjectsForUserSortedByDeadline(String userId) {
        return repository.getProjectsForUserSortedByDeadline(userId);
    }

    public LiveData<List<Project>> getProjectsForUserSortedByName(String userId) {
        return repository.getProjectsForUserSortedByName(userId);
    }

    public LiveData<Project> getProjectById(int projectId) {
        return repository.getProjectById(projectId);
    }

    public void insertProject(Project project) {
        repository.insertProject(project);
    }

    public void updateProject(Project project) {
        repository.updateProject(project);
    }

    public void deleteProject(Project project) {
        repository.deleteProject(project);
    }

    // Tasks
    public LiveData<List<Task>> getTasksForProject(int projectId) {
        return repository.getTasksForProject(projectId);
    }

    public void insertTask(Task task) {
        repository.insertTask(task);
    }

    public void updateTask(Task task) {
        repository.updateTask(task);
    }

    public void deleteTask(Task task) {
        repository.deleteTask(task);
    }

    // Time
    public LiveData<List<TimeEntry>> getTimeEntriesForProject(int projectId) {
        return repository.getTimeEntriesForProject(projectId);
    }

    public void insertTimeEntry(TimeEntry entry) {
        repository.insertTimeEntry(entry);
    }

    // Payments
    public LiveData<List<Payment>> getPaymentsForProject(int projectId) {
        return repository.getPaymentsForProject(projectId);
    }

    public LiveData<Double> getTotalPaymentsForProject(int projectId) {
        return repository.getTotalPaymentsForProject(projectId);
    }

    public void insertPayment(Payment payment) {
        repository.insertPayment(payment);
    }
}
