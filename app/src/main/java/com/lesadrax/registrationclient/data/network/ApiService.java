package com.lesadrax.registrationclient.data.network;

import com.lesadrax.registrationclient.data.model.LoginRequest;
import com.lesadrax.registrationclient.data.model.UserEntity;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("/login")
    Call<UserEntity> login(@Body LoginRequest request);
}
