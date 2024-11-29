package com.lesadrax.registrationclient.ui;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.lesadrax.registrationclient.MyApp;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.databinding.ActivityAddActorBinding;
import com.lesadrax.registrationclient.from.model.FormValue;
import com.lesadrax.registrationclient.from.utils.FormUtils;

import java.util.Map;
import java.util.Objects;

public class AddActorActivity extends AppCompatActivity {

    private long task;
    private Actor actor;

    private ActivityAddActorBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        b = ActivityAddActorBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        task = getIntent().getLongExtra("TASK", 0);
        actor = (Actor) getIntent().getSerializableExtra("ACTOR");

        b.form.setRes(R.raw.form_id);
        b.form.build();

        if (actor != null){
            b.form.buildField(actor.getFormValues());
        }

        b.back.setOnClickListener(v -> {
            onBackPressed();
        });
        b.btn.setOnClickListener(v -> {

            Map<String, FormValue> data = b.form.getFormData();

            if (data != null) {
                save(data);
            }
        });
    }

    boolean saving;
    private void save(Map<String, FormValue> data){
        if (saving) return;
        saving = true;
        AsyncTask.execute(() -> {
            Actor a = new Actor();
            a.setTask(task);
            if (data.get("lastname") != null && data.get("firstname") != null) {
                a.setName(Objects.requireNonNull(data.get("lastname")).getDisplay()
                        +" "+
                        data.get("firstname").getDisplay());
            }
            if (data.get("role") != null) {
                a.setRole(data.get("role").getDisplay());
            }
            a.setFormValues(data);
            if (actor == null){
                MyApp.getDatabase().actorDao().insertActor(a);
            } else {
                a.setId(actor.getId());
                MyApp.getDatabase().actorDao().updateActor(a);
            }
            runOnUiThread(() -> {
                startActivity(new Intent(AddActorActivity.this, FingerActivity.class));
                finish();
            });
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FormUtils.FilePickerResult(this, requestCode, resultCode, data);
    }

}