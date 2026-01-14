package com.yourpackage.freelancetaskmanager.data.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey
    @NonNull
    public String id; // Firebase UID

    public String email;

    public User(@NonNull String id, String email) {
        this.id = id;
        this.email = email;
    }
}
