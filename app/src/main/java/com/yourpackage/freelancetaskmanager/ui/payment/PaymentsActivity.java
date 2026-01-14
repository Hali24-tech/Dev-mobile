package com.yourpackage.freelancetaskmanager.ui.payment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.entities.Payment;
import com.yourpackage.freelancetaskmanager.viewmodel.ProjectViewModel;

public class PaymentsActivity extends AppCompatActivity {

    private int projectId;
    private ProjectViewModel viewModel;

    private PaymentAdapter adapter;
    private android.widget.ProgressBar pbBudget;
    private TextView tvBudget;
    private double currentBudget = 0.0;
    private double currentTotal = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payments);

        projectId = getIntent().getIntExtra("PROJECT_ID", -1);
        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);

        TextView tvTotal = findViewById(R.id.tvTotalEarnings);
        tvBudget = findViewById(R.id.tvProjectBudget);
        pbBudget = findViewById(R.id.pbBudgetProgress);

        EditText etAmount = findViewById(R.id.etAmount);
        Button btnAdd = findViewById(R.id.btnAddPayment);
        RecyclerView rv = findViewById(R.id.rvPayments);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PaymentAdapter();
        rv.setAdapter(adapter);

        if (projectId != -1) {
            viewModel.getPaymentsForProject(projectId).observe(this, payments -> {
                adapter.setPayments(payments);
            });

            viewModel.getTotalPaymentsForProject(projectId).observe(this, total -> {
                currentTotal = total != null ? total : 0.0;
                tvTotal.setText("Received: $" + String.format("%.2f", currentTotal));
                updateProgress();
            });

            viewModel.getProjectById(projectId).observe(this, project -> {
                if (project != null) {
                    currentBudget = project.budget;
                    tvBudget.setText("Budget: $" + String.format("%.2f", currentBudget));
                    updateProgress();
                }
            });
        }

        btnAdd.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString().trim();
            if (!amountStr.isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                Payment payment = new Payment();
                payment.projectId = projectId;
                payment.amount = amount;
                payment.date = System.currentTimeMillis();

                viewModel.insertPayment(payment);
                etAmount.setText("");
            } else {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void updateProgress() {
        if (currentBudget > 0) {
            int progress = (int) ((currentTotal / currentBudget) * 100);
            pbBudget.setProgress(progress);
        } else {
            pbBudget.setProgress(0);
        }
    }
}
