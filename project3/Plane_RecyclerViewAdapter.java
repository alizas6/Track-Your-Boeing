package com.example.project3;

//class for the recycle view implementation of the app!!

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Plane_RecyclerViewAdapter extends RecyclerView.Adapter<Plane_RecyclerViewAdapter.MyViewHolder> {
    private final RecyclerViewInterface recyclerViewInterface;
    Context context;
    ArrayList<PlaneCatalogModel> planeModels;
    public Plane_RecyclerViewAdapter(Context context, ArrayList<PlaneCatalogModel> planeModels, RecyclerViewInterface recyclerViewInterface){
        this.context=context;
        this.planeModels=planeModels;
        this.recyclerViewInterface=recyclerViewInterface;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater= LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.row_recycler_view,parent,false);
        return new Plane_RecyclerViewAdapter.MyViewHolder(view,recyclerViewInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull Plane_RecyclerViewAdapter.MyViewHolder holder, int position) {
        holder.model.setText(planeModels.get(position).getPlaneModel());
    }

    @Override
    public int getItemCount() {
        return planeModels.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{
        TextView model;
        public MyViewHolder(@NonNull View itemView,RecyclerViewInterface recyclerViewInterface) {
            super(itemView);
            model=itemView.findViewById(R.id.planeName);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(recyclerViewInterface!=null){
                        int pos=getAbsoluteAdapterPosition();
                        if(pos!=RecyclerView.NO_POSITION){
                            recyclerViewInterface.clickItem(pos);
                        }
                    }
                }
            });
        }
    }
}
