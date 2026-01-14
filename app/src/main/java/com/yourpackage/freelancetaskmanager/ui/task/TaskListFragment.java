package com.yourpackage.freelancetaskmanager.ui.task;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.yourpackage.freelancetaskmanager.R;
import com.yourpackage.freelancetaskmanager.data.entities.Task;
import com.yourpackage.freelancetaskmanager.viewmodel.ProjectViewModel;

public class TaskListFragment extends Fragment {

    private int projectId;
    private ProjectViewModel viewModel;
    private TaskAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_task_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            projectId = getArguments().getInt("PROJECT_ID", -1);
        }

        viewModel = new ViewModelProvider(requireActivity()).get(ProjectViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.rvTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new TaskAdapter(new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskClick(Task task) {
                // Handle edit if needed
            }

            @Override
            public void onTaskStatusChanged(Task task, boolean isDone) {
                task.status = isDone ? "DONE" : "IN_PROGRESS";
                viewModel.updateTask(task);
            }

            @Override
            public void onTaskOptionsClick(Task task, View view) {
                android.widget.PopupMenu popup = new android.widget.PopupMenu(getContext(), view);
                popup.getMenu().add("Edit");
                popup.getMenu().add("Delete");
                popup.setOnMenuItemClickListener(item -> {
                    if (item.getTitle().equals("Edit")) {
                        Intent intent = new Intent(getContext(), AddTaskActivity.class);
                        intent.putExtra("PROJECT_ID", projectId);
                        intent.putExtra("TASK_ID", task.id);
                        intent.putExtra("TASK_TITLE", task.title);
                        intent.putExtra("TASK_DESC", task.description);
                        intent.putExtra("TASK_DEADLINE", task.deadline);
                        intent.putExtra("TASK_STATUS", task.status);
                        startActivity(intent);
                    } else if (item.getTitle().equals("Delete")) {
                        viewModel.deleteTask(task);
                    }
                    return true;
                });
                popup.show();
            }
        });
        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = view.findViewById(R.id.fabAddTask);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AddTaskActivity.class);
            intent.putExtra("PROJECT_ID", projectId);
            startActivity(intent);
        });

        if (projectId != -1) {
            viewModel.getTasksForProject(projectId).observe(getViewLifecycleOwner(), tasks -> {
                adapter.setTasks(tasks);
            });
        }
    }
}
