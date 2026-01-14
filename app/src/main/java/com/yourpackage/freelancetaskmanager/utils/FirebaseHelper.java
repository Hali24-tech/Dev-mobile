package com.yourpackage.freelancetaskmanager.utils;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.yourpackage.freelancetaskmanager.data.entities.Project;

import java.util.HashMap;
import java.util.Map;

public class FirebaseHelper {

    private static FirebaseHelper instance;
    private final FirebaseAuth mAuth;
    private final FirebaseFirestore db;

    private FirebaseHelper() {
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // === Connexion aux émulateurs ===
        // 10.0.2.2 correspond à localhost depuis un Android Emulator
        mAuth.useEmulator("10.0.2.2", 9099);
        db.useEmulator("10.0.2.2", 8080);
    }

    public static synchronized FirebaseHelper getInstance() {
        if (instance == null) {
            instance = new FirebaseHelper();
        }
        return instance;
    }

    // Auth
    public FirebaseAuth getAuth() {
        return mAuth;
    }

    public FirebaseUser getCurrentUser() {
        return mAuth.getCurrentUser();
    }

    public void login(String email, String password, OnCompleteListener<AuthResult> listener) {
        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(listener);
    }

    public void register(String email, String password, OnCompleteListener<AuthResult> listener) {
        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(listener);
    }

    public void logout() {
        mAuth.signOut();
    }

    // Firestore - Project Sync
    public void saveProject(Project project) {
        if (getCurrentUser() == null)
            return;

        String userId = getCurrentUser().getUid();
        CollectionReference projectsRef = db.collection("users").document(userId).collection("projects");

        // If firestoreId is null, create a new document, else update
        // In a real sync, we'd handle this more robustly mapping local ID to remote ID
        // For simplicity:
        projectsRef.add(project);
    }

    public void fetchProjects(OnCompleteListener<QuerySnapshot> listener) {
        if (getCurrentUser() == null)
            return;
        String userId = getCurrentUser().getUid();
        db.collection("users").document(userId).collection("projects").get().addOnCompleteListener(listener);
    }

    // Add similar methods for Task, TimeEntry, Payment implementation as needed
}
