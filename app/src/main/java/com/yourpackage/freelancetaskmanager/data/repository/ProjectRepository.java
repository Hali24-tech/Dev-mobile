package com.yourpackage.freelancetaskmanager.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.yourpackage.freelancetaskmanager.data.dao.PaymentDao;
import com.yourpackage.freelancetaskmanager.data.dao.ProjectDao;
import com.yourpackage.freelancetaskmanager.data.dao.TaskDao;
import com.yourpackage.freelancetaskmanager.data.dao.TimeEntryDao;
import com.yourpackage.freelancetaskmanager.data.database.AppDatabase;
import com.yourpackage.freelancetaskmanager.data.entities.Payment;
import com.yourpackage.freelancetaskmanager.data.entities.Project;
import com.yourpackage.freelancetaskmanager.data.entities.Task;
import com.yourpackage.freelancetaskmanager.data.entities.TimeEntry;

import java.util.List;

public class ProjectRepository {

    private ProjectDao projectDao;
    private TaskDao taskDao;
    private TimeEntryDao timeEntryDao;
    private PaymentDao paymentDao;

    public ProjectRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        projectDao = db.projectDao();
        taskDao = db.taskDao();
        timeEntryDao = db.timeEntryDao();
        paymentDao = db.paymentDao();
    }

    // Projects
    public LiveData<List<Project>> getProjectsForUser(String userId) {
        return projectDao.getProjectsForUser(userId);
    }

    public LiveData<List<Project>> getProjectsForUserSortedByName(String userId) {
        return projectDao.getProjectsForUserSortedByName(userId);
    }

    public LiveData<List<Project>> getProjectsForUserSortedByDeadline(String userId) {
        return projectDao.getProjectsForUserSortedByDeadline(userId);
    }

    public LiveData<Project> getProjectById(int projectId) {
        return projectDao.getProjectById(projectId);
    }

    public void insertProject(Project project) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            projectDao.insert(project);
            // TODO: Trigger Cloud Sync here
        });
    }

    public void updateProject(Project project) {
        AppDatabase.databaseWriteExecutor.execute(() -> projectDao.update(project));
    }

    public void deleteProject(Project project) {
        AppDatabase.databaseWriteExecutor.execute(() -> projectDao.delete(project));
    }

    // Tasks
    public LiveData<List<Task>> getTasksForProject(int projectId) {
        return taskDao.getTasksForProject(projectId);
    }

    public void insertTask(Task task) {
        AppDatabase.databaseWriteExecutor.execute(() -> taskDao.insert(task));
    }

    public void updateTask(Task task) {
        AppDatabase.databaseWriteExecutor.execute(() -> taskDao.update(task));
    }

    public void deleteTask(Task task) {
        AppDatabase.databaseWriteExecutor.execute(() -> taskDao.delete(task));
    }

    // Time Entries
    public LiveData<List<TimeEntry>> getTimeEntriesForProject(int projectId) {
        return timeEntryDao.getTimeEntriesForProject(projectId);
    }

    public void insertTimeEntry(TimeEntry timeEntry) {
        AppDatabase.databaseWriteExecutor.execute(() -> timeEntryDao.insert(timeEntry));
    }

    // Payments
    public LiveData<List<Payment>> getPaymentsForProject(int projectId) {
        return paymentDao.getPaymentsForProject(projectId);
    }

    public LiveData<Double> getTotalPaymentsForProject(int projectId) {
        return paymentDao.getTotalPaymentsForProject(projectId);
    }

    public void insertPayment(Payment payment) {
        AppDatabase.databaseWriteExecutor.execute(() -> paymentDao.insert(payment));
    }
}
