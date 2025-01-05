package com.lesadrax.registrationclient.data.network;

import com.lesadrax.registrationclient.data.model.AuthenticateResponse;
import com.lesadrax.registrationclient.data.model.AuthenticationData;
import com.lesadrax.registrationclient.data.model.LoginRequest;
import com.lesadrax.registrationclient.data.model.LoginResponse;
import com.lesadrax.registrationclient.data.model.UserEntity;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("actors/bio-auth") // Remplacez "your-endpoint" par l'URL relative de votre API
    Call<AuthenticateResponse> authenticate(@Body AuthenticationData authenticationData);
}
