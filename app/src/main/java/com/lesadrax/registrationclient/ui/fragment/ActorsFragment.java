package com.lesadrax.registrationclient.ui.fragment;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.lesadrax.registrationclient.MyApp;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.databinding.FragmentActorsBinding;
import com.lesadrax.registrationclient.databinding.FragmentHomeBinding;
import com.lesadrax.registrationclient.ui.AddActorActivity;
import com.lesadrax.registrationclient.ui.OperationActivity;
import com.lesadrax.registrationclient.ui.adapter.ActorAdapter;

import java.util.ArrayList;
import java.util.List;

public class ActorsFragment extends Fragment {

    private ActorAdapter adapter;
    private final List<Actor> actors = new ArrayList<>();

    private FragmentActorsBinding b;

    public ActorsFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        b = FragmentActorsBinding.inflate(inflater, container, false);

        return b.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getView() == null || getContext() == null
                || getActivity() == null)
            return;

        b.add.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AddActorActivity.class);
            startActivity(intent);
        });
//        b.op.setOnClickListener(v -> {
//            Intent intent = new Intent(this, OperationActivity.class);
//            intent.putExtra("TASK", task.getId());
//            intent.putExtra("DATA", operation);
//            startActivity(intent);
//        });

        adapter = new ActorAdapter(getContext(), actors);
        b.rvMembers.setLayoutManager(new LinearLayoutManager(getContext()));
        b.rvMembers.setAdapter(adapter);

    }

    @Override
    public void onResume() {
        super.onResume();

        load();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        b = null;
    }

    private void load(){
        AsyncTask.execute(() -> {
            actors.clear();
            actors.addAll(MyApp.getDatabase().actorDao().getAllActors());
            requireActivity().runOnUiThread(() -> {
                adapter.notifyDataSetChanged();
//                b.opText.setText((operation == null) ? R.string.bcst : R.string.ccst);
            });
        });
    }
}
