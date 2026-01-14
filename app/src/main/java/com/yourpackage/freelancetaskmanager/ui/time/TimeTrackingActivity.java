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
    private java.util.List<com.yourpackage.freelancetaskmanager.data.entities.Task> projectTasks;
    private Integer selectedTaskId = null; // Nullable for general project time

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

            // Load tasks for spinner
            viewModel.getTasksForProject(projectId).observe(this, tasks -> {
                projectTasks = tasks;
                java.util.List<String> taskTitles = new java.util.ArrayList<>();
                taskTitles.add("General Project Time"); // Default option
                for (com.yourpackage.freelancetaskmanager.data.entities.Task task : tasks) {
                    taskTitles.add(task.title);
                }

                android.widget.ArrayAdapter<String> spinnerAdapter = new android.widget.ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item, taskTitles);
                spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                android.widget.Spinner spinnerTask = findViewById(R.id.spinnerTask);
                spinnerTask.setAdapter(spinnerAdapter);

                spinnerTask.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view,
                            int position, long id) {
                        if (position == 0) {
                            selectedTaskId = null;
                        } else {
                            if (projectTasks != null && position - 1 < projectTasks.size()) {
                                selectedTaskId = projectTasks.get(position - 1).id;
                            }
                        }
                    }

                    @Override
                    public void onNothingSelected(android.widget.AdapterView<?> parent) {
                        selectedTaskId = null;
                    }
                });
            });
        }

        findViewById(R.id.btnManualEntry).setOnClickListener(v -> showManualEntryDialog());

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
                entry.taskId = selectedTaskId;
                entry.startTime = startTime;
                entry.endTime = endTime;
                entry.duration = duration;

                viewModel.insertTimeEntry(entry);

                btnStart.setEnabled(true);
                btnStop.setEnabled(false);
            }
        });
    }

    private void showManualEntryDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Manual Time Entry");

        // Let's build programmatically for simplicity if easy, or just use basic
        // inputs.
        // Actually, Time Pickers are complex. Let's use DatePickerDialog then
        // TimePickerDialog.
        // For simplicity of this task, let's just ask for Duration in minutes via an
        // EditText.

        final android.widget.EditText input = new android.widget.EditText(this);
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        input.setHint("Duration in minutes");
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String durationText = input.getText().toString();
            if (!durationText.isEmpty()) {
                long durationMinutes = Long.parseLong(durationText);
                long durationMillis = durationMinutes * 60 * 1000;

                TimeEntry entry = new TimeEntry();
                entry.projectId = projectId;
                entry.taskId = selectedTaskId;
                entry.endTime = System.currentTimeMillis();
                entry.startTime = entry.endTime - durationMillis;
                entry.duration = durationMillis;

                viewModel.insertTimeEntry(entry);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }
}
