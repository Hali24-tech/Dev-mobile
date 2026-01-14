package com.yourpackage.freelancetaskmanager.utils;

import android.content.Context;

import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import java.util.concurrent.TimeUnit;

public class NotificationHelper {

    public static void scheduleReadinessCheck(Context context) {
        PeriodicWorkRequest deadlineRequest = new PeriodicWorkRequest.Builder(DeadlineWorker.class, 24, TimeUnit.HOURS)
                .setInitialDelay(1, TimeUnit.MINUTES) // Optional delay
                .build();

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "DeadlineCheck",
                ExistingPeriodicWorkPolicy.KEEP,
                deadlineRequest);
    }
}
