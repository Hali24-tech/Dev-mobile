package com.yourpackage.freelancetaskmanager.ui.time;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yourpackage.freelancetaskmanager.data.entities.TimeEntry;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TimeEntryAdapter extends RecyclerView.Adapter<TimeEntryAdapter.TimeViewHolder> {

    private List<TimeEntry> entries = new ArrayList<>();

    public void setEntries(List<TimeEntry> entries) {
        this.entries = entries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TimeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent,
                false);
        return new TimeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TimeViewHolder holder, int position) {
        TimeEntry entry = entries.get(position);
        holder.bind(entry);
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    static class TimeViewHolder extends RecyclerView.ViewHolder {
        private final TextView text1;
        private final TextView text2;

        public TimeViewHolder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }

        public void bind(TimeEntry entry) {
            long seconds = entry.duration / 1000;
            long minutes = seconds / 60;
            long hours = minutes / 60;

            text1.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes % 60, seconds % 60));

            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, HH:mm", Locale.US);
            text2.setText(sdf.format(new Date(entry.startTime)));
        }
    }
}
