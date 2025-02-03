package com.lesadrax.registrationclient.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.ActorModel;
import com.lesadrax.registrationclient.data.model.Role;

import java.util.List;

public class ActorInPVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final List<ActorModel> actorList;
    private static final int VIEW_TYPE_HEADER = 0;
    private static final int VIEW_TYPE_ITEM = 1;

    public ActorInPVAdapter(List<ActorModel> actorList) {
        this.actorList = actorList;
    }

    @Override
    public int getItemViewType(int position) {
        return position == 0 ? VIEW_TYPE_HEADER : VIEW_TYPE_ITEM;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_HEADER) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.actor_header, parent, false);
            return new HeaderViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.actor_row, parent, false);
            return new ActorViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ActorViewHolder) {
            ActorModel actor = actorList.get(position - 1); // Adjust for header
            ActorViewHolder actorHolder = (ActorViewHolder) holder;
            actorHolder.fullNameTextView.setText(actor.getFirstname() + " " + actor.getLastname());
            actorHolder.titleTextView.setText(Role.getRoleNameByCode(actor.getRole()));
            actorHolder.contactTextView.setText(actor.getContact());
            actorHolder.signatureTextView.setText(""); // Placeholder for signature
        }
    }

    @Override
    public int getItemCount() {
        return actorList.size() + 1; // +1 for header
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        public HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

    static class ActorViewHolder extends RecyclerView.ViewHolder {
        TextView fullNameTextView, titleTextView, contactTextView, signatureTextView;

        public ActorViewHolder(@NonNull View itemView) {
            super(itemView);
            fullNameTextView = itemView.findViewById(R.id.fullNameTextView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            contactTextView = itemView.findViewById(R.id.contactTextView);
            signatureTextView = itemView.findViewById(R.id.signatureTextView);
        }
    }
}
