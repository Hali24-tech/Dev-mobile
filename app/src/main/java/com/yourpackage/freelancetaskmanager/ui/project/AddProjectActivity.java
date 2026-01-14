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

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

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
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        if (getIntent().hasExtra("PROJECT_ID")) {
            projectId = getIntent().getIntExtra("PROJECT_ID", -1);
            if (projectId != -1 && getIntent().hasExtra("PROJECT_NAME")) {
                etName.setText(getIntent().getStringExtra("PROJECT_NAME"));
                etClient.setText(getIntent().getStringExtra("PROJECT_CLIENT"));
                etDescription.setText(getIntent().getStringExtra("PROJECT_DESC"));
                // Budget and deadline might need fetching or passing. For now, we assume user
                // re-enters or we pass them if stored.
                // Assuming we don't have them in intent, we leave them or fetch via ViewModel?
                // Fetching via ViewModel is safer but async.
                // Let's rely on basic info update for now, or fetch.
                // Fetching implies observing.
                viewModel.getProjectById(projectId).observe(this, project -> {
                    if (project != null) {
                        etName.setText(project.name);
                        etClient.setText(project.client);
                        etDescription.setText(project.description);
                        etBudget.setText(String.valueOf(project.budget));
                        deadlineInMillis = project.deadline;
                        createdAt = project.createdAt; // Capture createdAt
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                        tvDeadline.setText(sdf.format(new java.util.Date(deadlineInMillis)));
                        ((Button) findViewById(R.id.btnSave)).setText("Update Project");
                        ((android.widget.TextView) findViewById(R.id.tvTitle)).setText("Edit Project"); // Assuming
                                                                                                        // title view
                                                                                                        // exists or
                                                                                                        // header
                        if (getSupportActionBar() != null)
                            getSupportActionBar().setTitle("Edit Project");
                    }
                });
            }
        }
    }

    private int projectId = -1;

    @Override
    public boolean onOptionsItemSelected(@androidx.annotation.NonNull android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        if (deadlineInMillis != 0) {
            calendar.setTimeInMillis(deadlineInMillis);
        }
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

        if (projectId != -1) {
            project.id = projectId; // Preserve ID
            // createdAt should be preserved. We need to fetch it or pass it.
            // If we don't set it, it might be 0.
            // Best to fetch original project first.
            // But assume update queries only update specified fields? Room @Update updates
            // all fields by default.
            // We must preserve createdAt.
            // Since we observe project, we can store createdAt.
        } else {
            project.createdAt = System.currentTimeMillis();
        }

        if (projectId != -1) {
            // We need createdAt.
            // Quick hack: if we observed it, we have it.
            // But saveProject might run before observe? No, user has to click.
            // Let's store createdAt in a field.
            if (createdAt != 0)
                project.createdAt = createdAt;
            viewModel.updateProject(project);
        } else {
            viewModel.insertProject(project);
        }
        finish();
    }

    private long createdAt = 0; // Field to store createdAt
}
