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
    private ProjectViewModel viewModel;
    private EditText etTitle, etDesc;
    private TextView tvDeadline;
    private long deadlineInMillis = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        projectId = getIntent().getIntExtra("PROJECT_ID", -1);
        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);

        etTitle = findViewById(R.id.etTaskTitle);
        etDesc = findViewById(R.id.etTaskDesc);
        tvDeadline = findViewById(R.id.tvTaskDeadline);
        Button btnDeadline = findViewById(R.id.btnTaskDeadline);
        Button btnSave = findViewById(R.id.btnSaveTask);

        btnDeadline.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveTask());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(year, month, dayOfMonth);
            deadlineInMillis = calendar.getTimeInMillis();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            tvDeadline.setText(sdf.format(calendar.getTime()));
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show();
            return;
        }

        Task task = new Task();
        task.projectId = projectId;
        task.title = title;
        task.description = etDesc.getText().toString().trim();
        task.deadline = deadlineInMillis;
        task.status = "TODO";

        viewModel.insertTask(task);
        finish();
    }
}
