package com.yourpackage.freelancetaskmanager.ui.project;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.entities.Project;
import com.yourpackage.freelancetaskmanager.utils.FirebaseHelper;
import com.yourpackage.freelancetaskmanager.viewmodel.ProjectViewModel;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddProjectActivity extends AppCompatActivity {

    private EditText etName, etClient, etDescription, etBudget;
    private TextView tvDeadline;
    private long deadlineInMillis = 0;
    private ProjectViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_project);

        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);

        etName = findViewById(R.id.etName);
        etClient = findViewById(R.id.etClient);
        etDescription = findViewById(R.id.etDescription);
        etBudget = findViewById(R.id.etBudget);
        tvDeadline = findViewById(R.id.tvSelectedDeadline);

        Button btnDeadline = findViewById(R.id.btnDeadline);
        Button btnSave = findViewById(R.id.btnSave);

        btnDeadline.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveProject());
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

    private void saveProject() {
        String name = etName.getText().toString().trim();
        String client = etClient.getText().toString().trim();
        String budgetStr = etBudget.getText().toString().trim();

        if (name.isEmpty() || client.isEmpty() || deadlineInMillis == 0) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Project project = new Project();
        project.userId = FirebaseHelper.getInstance().getCurrentUser().getUid();
        project.name = name;
        project.client = client;
        project.description = etDescription.getText().toString().trim();
        project.budget = !budgetStr.isEmpty() ? Double.parseDouble(budgetStr) : 0.0;
        project.deadline = deadlineInMillis;
        project.createdAt = System.currentTimeMillis();

        viewModel.insertProject(project);
        finish();
    }
}
