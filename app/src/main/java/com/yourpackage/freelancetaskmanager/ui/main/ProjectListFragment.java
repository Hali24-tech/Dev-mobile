package com.yourpackage.freelancetaskmanager.ui.main;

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
import com.yourpackage.freelancetaskmanager.ui.project.AddProjectActivity;
import com.yourpackage.freelancetaskmanager.ui.project.ProjectDetailActivity;
import com.yourpackage.freelancetaskmanager.utils.FirebaseHelper;
import com.yourpackage.freelancetaskmanager.viewmodel.ProjectViewModel;

public class ProjectListFragment extends Fragment {

    private ProjectViewModel viewModel;
    private ProjectAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_project_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ProjectAdapter(project -> {
            Intent intent = new Intent(getContext(), ProjectDetailActivity.class);
            intent.putExtra("PROJECT_ID", project.id);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = view.findViewById(R.id.fabAddProject);
        fab.setOnClickListener(v -> startActivity(new Intent(getContext(), AddProjectActivity.class)));

        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);

        String userId = FirebaseHelper.getInstance().getCurrentUser().getUid();
        viewModel.getProjectsForUser(userId).observe(getViewLifecycleOwner(), projects -> {
            adapter.setProjects(projects);
        });

        // Trigger generic sync if needed or rely on Repository logic
    }
}
