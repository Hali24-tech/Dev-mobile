package com.yourpackage.freelancetaskmanager.ui.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.ui.payment.PaymentsActivity;
import com.yourpackage.freelancetaskmanager.ui.task.TaskListFragment;
import com.yourpackage.freelancetaskmanager.ui.time.TimeTrackingActivity;
import com.yourpackage.freelancetaskmanager.viewmodel.ProjectViewModel;

public class ProjectDetailActivity extends AppCompatActivity {

    private int projectId;
    private ProjectViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_project_detail);

        projectId = getIntent().getIntExtra("PROJECT_ID", -1);
        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvClient = findViewById(R.id.tvDetailClient);
        TextView tvDesc = findViewById(R.id.tvDetailDesc);

        viewModel.getProjectById(projectId).observe(this, project -> {
            if (project != null) {
                tvTitle.setText(project.name);
                tvClient.setText(project.client);
                tvDesc.setText(project.description);
            }
        });

        // Initialize Tasks Fragment default
        if (savedInstanceState == null) {
            TaskListFragment fragment = new TaskListFragment();
            Bundle args = new Bundle();
            args.putInt("PROJECT_ID", projectId);
            fragment.setArguments(args);

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.detailContainer, fragment)
                    .commit();
        }

        Button btnViewTime = findViewById(R.id.btnViewTime);
        btnViewTime.setOnClickListener(v -> {
            Intent intent = new Intent(this, TimeTrackingActivity.class);
            intent.putExtra("PROJECT_ID", projectId);
            startActivity(intent);
        });

        Button btnViewPayments = findViewById(R.id.btnViewPayments);
        btnViewPayments.setOnClickListener(v -> {
            Intent intent = new Intent(this, PaymentsActivity.class);
            intent.putExtra("PROJECT_ID", projectId);
            startActivity(intent);
        });

        Button btnViewTasks = findViewById(R.id.btnViewTasks);
        btnViewTasks.setOnClickListener(v -> {
            TaskListFragment fragment = new TaskListFragment();
            Bundle args = new Bundle();
            args.putInt("PROJECT_ID", projectId);
            fragment.setArguments(args);

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.detailContainer, fragment)
                    .commit();
        });
        // Back button support
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Project Details");
        }

        android.widget.ImageButton btnEdit = findViewById(R.id.btnEditProject);
        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(this, com.yourpackage.freelancetaskmanager.ui.project.AddProjectActivity.class);
            intent.putExtra("PROJECT_ID", projectId);
            // We need to pass current values to pre-fill
            TextView tTitle = findViewById(R.id.tvDetailTitle);
            TextView tClient = findViewById(R.id.tvDetailClient);
            TextView tDesc = findViewById(R.id.tvDetailDesc);
            intent.putExtra("PROJECT_NAME", tTitle.getText().toString());
            intent.putExtra("PROJECT_CLIENT", tClient.getText().toString());
            intent.putExtra("PROJECT_DESC", tDesc.getText().toString());
            // Need deadline too? It's not in the UI here. We'll fetch it in
            // AddProjectActivity or pass it if we store it.
            // For now, let AddProjectActivity fetch it if needed, or we rely on UI values.
            // Be safer to reload in AddProjectActivity or pass mostly correct data.
            startActivity(intent);
        });
    }

    @Override
    public boolean onOptionsItemSelected(@androidx.annotation.NonNull android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Go back
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
