package com.yourpackage.freelancetaskmanager.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.yourpackage.freelancetaskmanager.data.entities.Payment;

import java.util.List;

@Dao
public interface PaymentDao {
    @Query("SELECT * FROM payments WHERE projectId = :projectId ORDER BY date DESC")
    LiveData<List<Payment>> getPaymentsForProject(int projectId);

    @Query("SELECT SUM(amount) FROM payments WHERE projectId = :projectId")
    LiveData<Double> getTotalPaymentsForProject(int projectId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Payment payment);

    @Update
    void update(Payment payment);

    @Delete
    void delete(Payment payment);
}
