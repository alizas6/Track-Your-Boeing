package com.example.project3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EntriesAdapter extends RecyclerView.Adapter<EntriesAdapter.ViewHolder> {

    List<Entries> entriesList;

    public EntriesAdapter(List<Entries> entriesList) {
        this.entriesList = entriesList;
    }

    @NonNull
    @Override
    public EntriesAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_entry, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EntriesAdapter.ViewHolder holder, int position) {
        Entries entry = entriesList.get(position);

        // Display the entry info in one line
        holder.entryText.setText(
                entry.getPlaneModel() + " | " +
                        entry.getAirline() + " | " +
                        entry.getDestination() + " | " +
                        entry.getDate()
        );
    }

    @Override
    public int getItemCount() {
        return entriesList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView entryText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            entryText = itemView.findViewById(R.id.entryText);
        }
    }
}
