package com.lesadrax.registrationclient.ui.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.model.Task;
import com.lesadrax.registrationclient.ui.AddActorActivity;
import com.lesadrax.registrationclient.ui.TaskActivity;

import java.util.List;

public class ActorAdapter extends RecyclerView.Adapter<ActorAdapter.MyViewHolder> {


    private Context context;
    private List<Actor> data;

    public ActorAdapter(Context context, List<Actor> data) {
        this.context = context;
        this.data = data;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view;

        view = LayoutInflater.from(context).inflate(R.layout.item_actor, viewGroup, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int i) {

        final Actor d = data.get(i);

        holder.header.setText(d.getRole());
        holder.name.setText(d.getName());

        holder.container.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddActorActivity.class);
            intent.putExtra("TASK", d.getId());
            intent.putExtra("ACTOR", d);
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return data.size();
    }


    public static class MyViewHolder extends RecyclerView.ViewHolder {
        private View container;
        private TextView header, name;
        private MyViewHolder(@NonNull View itemView) {
            super(itemView);
            container = itemView.findViewById(R.id.container);
            header = itemView.findViewById(R.id.header);
            name = itemView.findViewById(R.id.name);
        }
    }

}
