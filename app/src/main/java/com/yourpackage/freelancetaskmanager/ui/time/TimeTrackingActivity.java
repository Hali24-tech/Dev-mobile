package com.yourpackage.freelancetaskmanager.ui.time;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.Chronometer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.entities.TimeEntry;
import com.yourpackage.freelancetaskmanager.viewmodel.ProjectViewModel;

public class TimeTrackingActivity extends AppCompatActivity {

    private int projectId;
    private ProjectViewModel viewModel;
    private Chronometer chronometer;
    private boolean isRunning;
    private long startTime;
    private TimeEntryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_time_tracking);

        projectId = getIntent().getIntExtra("PROJECT_ID", -1);
        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);

        chronometer = findViewById(R.id.chronometer);
        Button btnStart = findViewById(R.id.btnStartTimer);
        Button btnStop = findViewById(R.id.btnStopTimer);
        RecyclerView rv = findViewById(R.id.rvTimeEntries);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TimeEntryAdapter();
        rv.setAdapter(adapter);

        if (projectId != -1) {
            viewModel.getTimeEntriesForProject(projectId).observe(this, entries -> {
                adapter.setEntries(entries);
            });
        }

        btnStart.setOnClickListener(v -> {
            if (!isRunning) {
                chronometer.setBase(SystemClock.elapsedRealtime());
                chronometer.start();
                isRunning = true;
                startTime = System.currentTimeMillis();
                btnStart.setEnabled(false);
                btnStop.setEnabled(true);
            }
        });

        btnStop.setOnClickListener(v -> {
            if (isRunning) {
                chronometer.stop();
                isRunning = false;
                long endTime = System.currentTimeMillis();
                long duration = SystemClock.elapsedRealtime() - chronometer.getBase();

                TimeEntry entry = new TimeEntry();
                entry.projectId = projectId;
                entry.startTime = startTime;
                entry.endTime = endTime;
                entry.duration = duration;

                viewModel.insertTimeEntry(entry);

                btnStart.setEnabled(true);
                btnStop.setEnabled(false);
            }
        });
    }
}
