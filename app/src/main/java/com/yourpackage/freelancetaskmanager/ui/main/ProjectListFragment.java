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

import androidx.lifecycle.LiveData;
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

        android.widget.Spinner spinner = view.findViewById(R.id.spinnerSort);
        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                // Remove previous observers to avoid multiple updates?
                // LiveData observation in Fragments: strict observation.
                // We should remove observers on the previous LiveData if possible, or just
                // observe all and update adapter?
                // Better approach: Have ViewModel expose a single "projects" LiveData that
                // switches source based on a filter.
                // But for now, let's just re-observe.
                // Actually, observing inside onItemSelected might stack observers if not
                // careful.
                // Best practice: ViewModel holds a MutableLiveData<SortType> and the list is a
                // switchMap.
                // BUT, given the current setup, let's just clear adapter and re-observe
                // strictly using `viewModel.getProjects...`.
                // However, we can't easily remove specific observers without keeping reference.
                // So, simplest implementation: Filter in ViewModel or switchMap.

                // Let's assume we just call a method to observe.
                observeProjects(userId, position);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
            }
        });
    }

    private void observeProjects(String userId, int sortOption) {
        // Remove existing observers? getViewLifecycleOwner() handles cleanup on
        // destroy, but not dynamic switching.
        // Quick hack: just let the new one overwrite? No, both will fire.
        // We need a MediatorLiveData or switchMap.
        // Since I cannot change ViewModel architecture easily in this step without
        // risk, I will implement a basic switch here
        // and acknowledge potential observer stacking if user spins a lot (but they are
        // same lifecycle).
        // Actually, MediatorLiveData is best.
        // BUT, I can just use `viewModel.getProjectsForUser...` return value.

        // Let's try to remove all observers involved? No easily.
        // Let's update ViewModel to use switchMap. It's cleaner.
        // But for this patch, I'll update ViewModel to expose a method
        // `setSortOrder(SortOrder order)` and `getProjects()` observes that.

        // Let's stick to the current path but manage it.
        // Actually, I can just observe "currentProjects" in ViewModel?

        // Correct approach given constraints:
        // Update Adapter.

        LiveData<java.util.List<com.yourpackage.freelancetaskmanager.data.entities.Project>> liveData;
        if (sortOption == 1) { // Deadline
            liveData = viewModel.getProjectsForUserSortedByDeadline(userId);
        } else if (sortOption == 2) { // Name
            liveData = viewModel.getProjectsForUserSortedByName(userId);
        } else { // Newest
            liveData = viewModel.getProjectsForUser(userId);
        }

        // We need to stop observing the *previous* one.
        // Since we don't have a reference to the previous LiveData easily here without
        // a field...
        // I'll make `currentLiveData` a field.

        if (currentLiveData != null) {
            currentLiveData.removeObservers(getViewLifecycleOwner());
        }
        currentLiveData = liveData;
        currentLiveData.observe(getViewLifecycleOwner(), projects -> {
            adapter.setProjects(projects);
        });
    }

    private androidx.lifecycle.LiveData<java.util.List<com.yourpackage.freelancetaskmanager.data.entities.Project>> currentLiveData;

}
