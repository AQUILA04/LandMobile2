package com.lesadrax.registrationclient.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.gson.JsonObject;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.utis.DataUtils;
import com.lesadrax.registrationclient.databinding.DialogSyncBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class SyncDialog extends Dialog {

    private List<Actor> data = new ArrayList<>();

    private DialogSyncBinding b;

    public SyncDialog(@NonNull Context context) {
        super(context);
    }

    public SyncDialog(@NonNull Context context, List<Actor> actors) {
        super(context);
        this.data = actors;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        b = DialogSyncBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        Objects.requireNonNull(getWindow()).setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        sync();
    }

    private void sync(){
        b.progressPan.setVisibility(View.VISIBLE);
        b.resultPan.setVisibility(View.GONE);

        for (Actor actor : data){
            JsonObject object = DataUtils.actorData(actor, UUID.randomUUID().toString());
            if (object != null){
                System.out.println(object);
            }
        }
    }

}
