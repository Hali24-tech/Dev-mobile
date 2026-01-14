package com.yourpackage.freelancetaskmanager.ui.task;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.entities.Task;
import com.yourpackage.freelancetaskmanager.viewmodel.ProjectViewModel;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddTaskActivity extends AppCompatActivity {

    private int projectId;
    private int taskId = -1;
    private ProjectViewModel viewModel;
    private EditText etTitle, etDesc;
    private TextView tvDeadline;
    private long deadlineInMillis = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        projectId = getIntent().getIntExtra("PROJECT_ID", -1);
        taskId = getIntent().getIntExtra("TASK_ID", -1);
        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);

        etTitle = findViewById(R.id.etTaskTitle);
        etDesc = findViewById(R.id.etTaskDesc);
        tvDeadline = findViewById(R.id.tvTaskDeadline);
        Button btnDeadline = findViewById(R.id.btnTaskDeadline);
        Button btnSave = findViewById(R.id.btnSaveTask);

        btnDeadline.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveTask());

        setupStatusSpinner();

        if (taskId != -1) {
            loadTaskData();
        }
    }

    private void loadTaskData() {
        if (getIntent().hasExtra("TASK_TITLE")) {
            etTitle.setText(getIntent().getStringExtra("TASK_TITLE"));
            etDesc.setText(getIntent().getStringExtra("TASK_DESC"));
            deadlineInMillis = getIntent().getLongExtra("TASK_DEADLINE", 0);
            if (deadlineInMillis > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                tvDeadline.setText(new java.util.Date(deadlineInMillis).toString()); // formatting in showDatePicker is
                                                                                     // different, keeping simple here
                                                                                     // or match
                // Re-using same format
                SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                tvDeadline.setText(sdf2.format(new java.util.Date(deadlineInMillis)));
            }

            String status = getIntent().getStringExtra("TASK_STATUS");
            if (status != null) {
                android.widget.Spinner spinner = findViewById(R.id.spinnerStatus);
                android.widget.ArrayAdapter adapter = (android.widget.ArrayAdapter) spinner.getAdapter();
                int position = adapter.getPosition(status);
                if (position >= 0)
                    spinner.setSelection(position);
            }
            ((Button) findViewById(R.id.btnSaveTask)).setText("Update Task");
        }
    }

    private void setupStatusSpinner() {
        android.widget.Spinner spinner = findViewById(R.id.spinnerStatus);
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, new String[] { "TODO", "IN_PROGRESS", "DONE" });
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        if (deadlineInMillis > 0) {
            c.setTimeInMillis(deadlineInMillis);
        }
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(year1, monthOfYear, dayOfMonth);
                    deadlineInMillis = calendar.getTimeInMillis();

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                    tvDeadline.setText(sdf.format(calendar.getTime()));
                }, year, month, day);
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        datePickerDialog.show();
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show();
            return;
        }

        android.widget.Spinner spinner = findViewById(R.id.spinnerStatus);
        String status = spinner.getSelectedItem().toString();

        Task task = new Task();
        if (taskId != -1)
            task.id = taskId;
        task.projectId = projectId;
        task.title = title;
        task.description = etDesc.getText().toString().trim();
        task.deadline = deadlineInMillis;
        task.status = status;

        if (taskId == -1) {
            viewModel.insertTask(task);
        } else {
            viewModel.updateTask(task);
        }
        finish();
    }
}
