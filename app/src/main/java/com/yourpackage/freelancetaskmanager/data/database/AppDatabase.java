package com.yourpackage.freelancetaskmanager.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.yourpackage.freelancetaskmanager.data.dao.PaymentDao;
import com.yourpackage.freelancetaskmanager.data.dao.ProjectDao;
import com.yourpackage.freelancetaskmanager.data.dao.TaskDao;
import com.yourpackage.freelancetaskmanager.data.dao.TimeEntryDao;
import com.yourpackage.freelancetaskmanager.data.entities.Payment;
import com.yourpackage.freelancetaskmanager.data.entities.Project;
import com.yourpackage.freelancetaskmanager.data.entities.Task;
import com.yourpackage.freelancetaskmanager.data.entities.TimeEntry;
import com.yourpackage.freelancetaskmanager.data.entities.User;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = { User.class, Project.class, Task.class, TimeEntry.class,
        Payment.class }, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ProjectDao projectDao();

    public abstract TaskDao taskDao();

    public abstract TimeEntryDao timeEntryDao();

    public abstract PaymentDao paymentDao();

    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "freelancer_task_manager_db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
