package com.example.lab_8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onClick(Animal animal);
    }

    private List<Animal> animals;
    private OnItemClickListener listener;

    public AnimalAdapter(List<Animal> animals, OnItemClickListener listener) {
        this.animals = animals;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        ImageView imageView;

        public ViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.tvAnimal);
            imageView = view.findViewById(R.id.imgAnimal);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_animal, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Animal animal = animals.get(position);

        holder.textView.setText(animal.getName());
        holder.imageView.setImageResource(animal.getImageResource());

        holder.itemView.setOnClickListener(v -> listener.onClick(animal));
    }

    @Override
    public int getItemCount() {
        return animals.size();
    }
}