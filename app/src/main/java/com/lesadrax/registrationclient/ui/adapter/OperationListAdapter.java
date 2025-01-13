package com.lesadrax.registrationclient.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.OperationModel;

import java.util.ArrayList;
import java.util.List;

public class OperationListAdapter extends RecyclerView.Adapter<OperationListAdapter.OperationListViewHolder>{
    private  List<OperationModel> operationList = new ArrayList<>();
    private  String type;
    private Context context;
    @NonNull
    @Override
    public OperationListAdapter.OperationListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new OperationListAdapter.OperationListViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OperationListAdapter.OperationListViewHolder holder, int position) {
      OperationModel data = operationList.get(position);
      holder.header.setText(data.getNup());
      holder.pv.setVisibility(View.GONE);
    }

    @Override
    public int getItemCount() {
        return operationList.size();
    }

    public class OperationListViewHolder extends RecyclerView.ViewHolder {

        TextView header;
        Button pv;
        public OperationListViewHolder(@NonNull View itemView) {
            super(itemView);
            header = itemView.findViewById(R.id.header);
            pv = itemView.findViewById(R.id.pv);
        }
    }

    public void addOperation(List<OperationModel> operations) {
        operationList.addAll(operations);
        notifyDataSetChanged();
    }
}
