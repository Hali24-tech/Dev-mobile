package com.yourpackage.freelancetaskmanager;


import android.app.Application;
import com.yourpackage.freelancetaskmanager.data.database.AppDatabase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
public class FreelancerTaskManagerApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize Firebase
        FirebaseApp.initializeApp(this);

        // Initialize Database (optional early init, usually lazy loaded via singleton)
        // AppDatabase.getDatabase(this);
        FirebaseFirestore firestore = FirebaseFirestore.getInstance();
        firestore.useEmulator("10.0.2.2", 8080);
        FirebaseAuth auth = FirebaseAuth.getInstance();
        auth.useEmulator("10.0.2.2", 9099);

        com.yourpackage.freelancetaskmanager.utils.NotificationHelper.scheduleReadinessCheck(this);
    }
}
