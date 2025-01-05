package com.lesadrax.registrationclient.ui;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.databinding.ActivityLoginBinding;
import com.lesadrax.registrationclient.ui.activity.MainActivity;

import java.util.List;

public class LoginActivity extends AppCompatActivity {
    ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.btn.setOnClickListener(v->{
            connect();
        });
    }

    public void connect(){
        String id = binding.et.getText().toString().trim();
        String password = binding.password.getText().toString().trim();

        if(id.isEmpty() || password. isEmpty()){
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_LONG).show();
        }
        else if(!id.equals("ops1") && !password.equals("123456")){
            Toast.makeText(this, "Identifiants incorrects", Toast.LENGTH_LONG).show();

        }
        else{
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }
    }

}
