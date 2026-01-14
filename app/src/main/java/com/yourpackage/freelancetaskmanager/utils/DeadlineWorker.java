package com.yourpackage.freelancetaskmanager.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.database.AppDatabase;
import com.yourpackage.freelancetaskmanager.data.entities.Project;
import com.yourpackage.freelancetaskmanager.data.entities.Task;

import java.util.List;

public class DeadlineWorker extends Worker {

    private static final String CHANNEL_ID = "deadline_channel";

    public DeadlineWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        checkDeadlines();
        return Result.success();
    }

    private void checkDeadlines() {
        AppDatabase db = AppDatabase.getDatabase(getApplicationContext());
        String userId = com.google.firebase.auth.FirebaseAuth.getInstance().getUid();

        if (userId == null)
            return;

        // Check Projects (Sync method needed or execute on disk thread - Worker runs on
        // bg thread usually)
        List<Project> projects = db.projectDao().getProjectsForUserSync(userId);
        long currentTime = System.currentTimeMillis();
        long twoDaysInMillis = 2 * 24 * 60 * 60 * 1000L;

        for (Project project : projects) {
            long diff = project.deadline - currentTime;
            if (diff > 0 && diff < twoDaysInMillis) {
                sendNotification("Project Deadline Approaching", "Project '" + project.name + "' is due soon!");
            }
        }

        // Ideally check tasks too, but that requires more complex queries or iterating
        // all projects
        // For simple demo, we iterate projects then query tasks
        for (Project project : projects) {
            List<Task> tasks = db.taskDao().getTasksForProjectSync(project.id);
            for (Task task : tasks) {
                if ("DONE".equals(task.status))
                    continue;
                long diff = task.deadline - currentTime;
                if (diff > 0 && diff < twoDaysInMillis) {
                    sendNotification("Task Deadline Approaching", "Task '" + task.title + "' is due soon!");
                }
            }
        }
    }

    private void sendNotification(String title, String message) {
        NotificationManager notificationManager = (NotificationManager) getApplicationContext()
                .getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Deadlines",
                    NotificationManager.IMPORTANCE_DEFAULT);
            notificationManager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }
}
