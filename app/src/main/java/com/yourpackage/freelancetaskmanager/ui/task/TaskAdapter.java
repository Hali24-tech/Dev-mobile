package com.yourpackage.freelancetaskmanager.ui.task;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.entities.Task;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> tasks = new ArrayList<>();
    private final OnTaskClickListener listener;

    public interface OnTaskClickListener {
        void onTaskClick(Task task);

        void onTaskStatusChanged(Task task, boolean isDone);

        void onTaskOptionsClick(Task task, View view);
    }

    public TaskAdapter(OnTaskClickListener listener) {
        this.listener = listener;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);
        holder.bind(task, listener);
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvTitle;
        private final TextView tvDeadline;
        private final CheckBox cbStatus;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvDeadline = itemView.findViewById(R.id.tvTaskDeadline);
            cbStatus = itemView.findViewById(R.id.cbTaskStatus);
        }

        public void bind(Task task, OnTaskClickListener listener) {
            tvTitle.setText(task.title);

            if (task.deadline > 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("MMM dd", Locale.US);
                tvDeadline.setText("Due: " + sdf.format(new Date(task.deadline)));
                tvDeadline.setVisibility(View.VISIBLE);
            } else {
                tvDeadline.setVisibility(View.GONE);
            }

            cbStatus.setChecked("DONE".equals(task.status));

            itemView.setOnClickListener(v -> listener.onTaskClick(task));
            cbStatus.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (buttonView.isPressed()) {
                    listener.onTaskStatusChanged(task, isChecked);
                }
            });

            // Assuming btnTaskOptions is found in constructor - waiting for next step to
            // add field
            android.widget.ImageButton btnOptions = itemView.findViewById(R.id.btnTaskOptions);
            btnOptions.setOnClickListener(v -> listener.onTaskOptionsClick(task, v));
        }
    }
}
