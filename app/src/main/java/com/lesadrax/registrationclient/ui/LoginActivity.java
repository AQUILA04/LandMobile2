package com.lesadrax.registrationclient.ui;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import com.lesadrax.registrationclient.R;
import com.lesadrax.registrationclient.data.model.LoginRequest;
import com.lesadrax.registrationclient.data.model.LoginResponse;
import com.lesadrax.registrationclient.data.network.ApiService;
import com.lesadrax.registrationclient.data.network.RetrofitClient;
import com.lesadrax.registrationclient.data.network.RetrofitClientSimple;
import com.lesadrax.registrationclient.databinding.ActivityLoginBinding;
import com.lesadrax.registrationclient.sessionManager.SessionManager;
import com.lesadrax.registrationclient.ui.activity.MainActivity;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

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
       else{
           sendRequest(id, password);
            //login(id, password);
        }
    }


    public void sendRequest(String username, String password){
        ProgressDialog progressDialog = new ProgressDialog(LoginActivity.this);
        progressDialog.setMessage("Connexion en cours... ");
        LoginRequest request = new LoginRequest(username, password);

        // Appel de l'API
        ApiService apiService = RetrofitClientSimple.getClient().create(ApiService.class);
        Call<LoginResponse> call = apiService.login(request);
        progressDialog.show();
        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Succès
                    runOnUiThread(progressDialog::dismiss);
                    LoginResponse loginResponse = response.body();
                    Log.d("*******Token", "=======> "+loginResponse.getAccessToken());
                    //Toast.makeText(LoginActivity.this, "Token: " + loginResponse.getAccessToken(), Toast.LENGTH_SHORT).show();
                    SessionManager sessionManager = new SessionManager(LoginActivity.this);
                    sessionManager.saveAccessToken(loginResponse.getAccessToken());
                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish();
                } else {
                    // Erreur
                    runOnUiThread(progressDialog::dismiss);
                    Toast.makeText(LoginActivity.this, "Identifants incorrects", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                runOnUiThread(progressDialog::dismiss);
                // Échec de la requête
                Toast.makeText(LoginActivity.this, "Échec: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("API_ERROR", t.getMessage(), t);
            }
        });
    }

    private void login(String username, String password) {
        // Vérification des identifiants
        if ("joseph".equals(username) && "123456".equals(password)) {
            // Redirection vers MainActivity
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish(); // Optionnel : Ferme l'activité actuelle
        } else {
            // Affichage d'un toast pour les identifiants incorrects
            Toast.makeText(this, "Identifiants incorrects", Toast.LENGTH_LONG).show();
        }
    }


}


