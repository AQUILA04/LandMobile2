package com.lesadrax.registrationclient.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.gson.JsonObject;
import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.model.SynchroData;
import com.lesadrax.registrationclient.data.network.ApiService;
import com.lesadrax.registrationclient.data.network.RetrofitClient;
import com.lesadrax.registrationclient.data.utis.DataUtils;
import com.lesadrax.registrationclient.databinding.DialogSyncBinding;
import com.lesadrax.registrationclient.sessionManager.SessionManager;
import com.lesadrax.registrationclient.ui.SignatureActivity;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SyncDialog extends Dialog {

    private List<Actor> data = new ArrayList<>();

    private  int totalData;

    private int totalToSync;

    int count = 0;

    private DialogSyncBinding b;

    public SyncDialog(@NonNull Context context) {
        super(context);
    }

    ApiService apiService;

    String batchNumber;

    public SyncDialog(@NonNull Context context, List<Actor> actors, int totalData) {
        super(context);
        this.data = actors;
        this.totalData = totalData;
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
        String token = new SessionManager(getContext()).getAccessToken();
        apiService = RetrofitClient.getClient(token).create(ApiService.class);
        Log.d("****Token", "======> "+token);
        System.out.println(token);
        totalToSync = data.size();
        SynchroData initData = new SynchroData(data.size(), totalData);

        apiService.sendSynchroData(initData).enqueue(new Callback<SynchroData>() {
            @Override
            public void onResponse(@NonNull Call<SynchroData> call, @NonNull Response<SynchroData> response) {
                if (response.isSuccessful()) {
                    if(response.body() != null){
                        batchNumber = response.body().getBatchNumber();
                        Log.d("*****Batch", "=====> "+batchNumber);
                    }
                    for (Actor actor : data){
                        JsonObject object = DataUtils.actorData(actor, batchNumber);
                        if(object != null)
                            Log.d("*****SUCCESS", "=====>  "+object);
                        createSyncActor(object);
                    }
                } else {
                    System.out.println("Erreur : " + response.code());
                    try {
                        Log.d("*****Error", "=====> INIT NOT RESPONSE "+response.errorBody().string());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

            @Override
            public void onFailure(Call<SynchroData> call, Throwable t) {

            }
        });


    }

    private void createSyncActor(JsonObject object){

       if(object == null){
           count ++;
           getFinishInfo();
       }
       else{
           apiService.createActor(object).enqueue(new Callback<Void>() {
               @Override
               public void onResponse(Call<Void> call, Response<Void> response) {
                   count ++;
                   if(response.isSuccessful()){
                       Log.d("*****SUCCESS", "=====> SEND RESPONSE ");

                   }
                   else{
                       try {
                           Log.d("*****Error", "=====> SEND NOT RESPONSE "+response.errorBody().string());
                       } catch (IOException e) {
                           throw new RuntimeException(e);
                       }
                   }

                   getFinishInfo();
               }

               @Override
               public void onFailure(Call<Void> call, Throwable t) {
                   count++;
                   getFinishInfo();
               }
           });
       }
    }


    private void getFinishInfo(){
        if(totalToSync == count){
            apiService.finishSynchro(batchNumber).enqueue(new Callback<SynchroData>() {
                @Override
                public void onResponse(Call<SynchroData> call, Response<SynchroData> response) {
                    if(response.isSuccessful()){

                        SynchroData synchroData = response.body();
                        b.progressPan.setVisibility(View.GONE);
                        b.resultPan.setVisibility(View.VISIBLE);
                        if(synchroData != null){
                            b.sent.setText(synchroData.getSynchroCandidateCount());
                            b.received.setText(synchroData.getTotalReceivedCount());
                            b.validated.setText(synchroData.getSuccessPacketCount());
                            b.error.setText(synchroData.getFailedPacketCount());
                        }

                    }
                    else{
                        Log.d("*****Error", "=====> FINISH NOT RESPONSE "+response.code());
                        try {
                            Log.d("*****Error", "=====> FINISH NOT RESPONSE "+response.errorBody().string());
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }

                @Override
                public void onFailure(Call<SynchroData> call, Throwable t) {
                    Log.d("*****Error", "=====> FINISH FAILURE"+t.getMessage());
                }
            });
        }
    }

}
