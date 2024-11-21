package com.lesadrax.registrationclient.ui;

import android.os.AsyncTask;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.lesadrax.registrationclient.MyApp;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Task;
import com.lesadrax.registrationclient.databinding.ActivityMainBinding;
import com.lesadrax.registrationclient.databinding.ActivityTaskListBinding;
import com.lesadrax.registrationclient.ui.adapter.TaskAdapter;

import java.util.ArrayList;
import java.util.List;

public class TaskListActivity extends AppCompatActivity {

    private TaskAdapter adapter;
    private final List<Task> tasks = new ArrayList<>();

    private ActivityTaskListBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityTaskListBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        adapter = new TaskAdapter(this, tasks);
        b.rv.setLayoutManager(new LinearLayoutManager(this));
        b.rv.setAdapter(adapter);

        load();
    }

    private void load(){
        AsyncTask.execute(() -> {
            tasks.addAll(MyApp.getDatabase().taskDao().getAllTasks());
            runOnUiThread(() -> {
                adapter.notifyDataSetChanged();
            });
        });
    }
}