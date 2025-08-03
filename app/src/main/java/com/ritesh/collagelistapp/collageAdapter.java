package com.ritesh.collagelistapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class collageAdapter extends RecyclerView.Adapter<collageAdapter.CollageViewHolder> {
    Context context;
    List<Collage> list;

    public collageAdapter(Context c,List<Collage> l){
        this.context =c;
        this.list = l;

    }
    @NonNull
    @Override
    public collageAdapter.CollageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.collage_item,parent,false);
        return new CollageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull collageAdapter.CollageViewHolder holder, int position) {
        Collage collage = list.get(position);
        holder.location.setText(collage.location);
        holder.name.setText(collage.name);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class CollageViewHolder extends RecyclerView.ViewHolder{

        TextView name, location;

        public CollageViewHolder(@NonNull View itemView) {
            super(itemView);
            name =itemView.findViewById(R.id.collageName);
            location = itemView.findViewById(R.id.collageLocation);
        }
    }
}
