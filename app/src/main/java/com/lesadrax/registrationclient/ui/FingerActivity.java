package com.lesadrax.registrationclient.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.databinding.ActivityFingerBinding;
import com.lesadrax.registrationclient.databinding.ActivityOperationBinding;

import java.util.ArrayList;

public class FingerActivity extends AppCompatActivity {
   ActivityFingerBinding b;

   ArrayList<String> fingerNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityFingerBinding.inflate(getLayoutInflater());

        setContentView(b.getRoot());
        //
        fingerNames = new ArrayList<>();
        fingerNames.add("Pouce Gauche");
        fingerNames.add("Index Gauche");
        fingerNames.add("Majeur Gauche");
        fingerNames.add("Annulaire Gauche");
        fingerNames.add("Auriculaire Gauche");
        fingerNames.add("Pouce Droit");
        fingerNames.add("Index Droit");
        fingerNames.add("Majeur Droit");
        fingerNames.add("Annulaire Droit");
        fingerNames.add("Auriculaire Droit");
        //
        ArrayAdapter<String> fingerAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, fingerNames);
        b.handList.setAdapter(fingerAdapter);
        b.handList.setOnItemClickListener((parent, view, position, id) -> b.fingerImage.setImageResource(R.drawable.fg_icon));


        b.scan.setOnClickListener(v->{
            b.fingerImage.setImageResource(R.drawable.scanned_image_finger);
        });

        b.btn.setOnClickListener(v->{
            finish();
        });
    }
}