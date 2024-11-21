package com.lesadrax.registrationclient.ui;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.lesadrax.registrationclient.MyApp;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.model.Operation;
import com.lesadrax.registrationclient.data.model.Task;
import com.lesadrax.registrationclient.databinding.ActivityTaskBinding;
import com.lesadrax.registrationclient.ui.adapter.ActorAdapter;
import com.lesadrax.registrationclient.ui.adapter.TaskAdapter;

import java.util.ArrayList;
import java.util.List;

public class TaskActivity extends AppCompatActivity {

    private Task task;
    private ActorAdapter adapter;
    private final List<Actor> actors = new ArrayList<>();
    private Operation operation;

    private ActivityTaskBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        b = ActivityTaskBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        task = (Task) getIntent().getSerializableExtra("DATA");

        if (task == null){
            finish();
            return;
        }

        b.addActor.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddActorActivity.class);
            intent.putExtra("TASK", task.getId());
            startActivity(intent);
        });
        b.op.setOnClickListener(v -> {
            Intent intent = new Intent(this, OperationActivity.class);
            intent.putExtra("TASK", task.getId());
            intent.putExtra("DATA", operation);
            startActivity(intent);
        });

        adapter = new ActorAdapter(this, actors);
        b.rvMembers.setLayoutManager(new LinearLayoutManager(this));
        b.rvMembers.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        load();
    }

    private void load(){
        AsyncTask.execute(() -> {
            actors.clear();
            actors.addAll(MyApp.getDatabase().actorDao().getActorByTask(task.getId()));
            operation = MyApp.getDatabase().operationDao().getOperationByTask(task.getId());
            runOnUiThread(() -> {
                adapter.notifyDataSetChanged();
                b.opText.setText((operation == null) ? R.string.bcst : R.string.ccst);
            });
        });
    }


}