package com.lesadrax.registrationclient.data.network;

import com.lesadrax.registrationclient.data.model.AuthenticateResponse;
import com.lesadrax.registrationclient.data.model.AuthenticationData;
import com.lesadrax.registrationclient.data.model.LoginRequest;
import com.lesadrax.registrationclient.data.model.LoginResponse;
import com.lesadrax.registrationclient.data.model.SynchroData;
import com.lesadrax.registrationclient.data.model.UserEntity;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {
    @POST("api/auth/signin")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("lang-reg/api/v1/actors/bio-auth") // Remplacez "your-endpoint" par l'URL relative de votre API
    Call<AuthenticateResponse> authenticate(@Body AuthenticationData authenticationData);

    @POST("lang-reg/api/v1/synchro-histories/init-synchro") // Remplacez par le chemin correct de votre API
    Call<SynchroData> sendSynchroData(@Body SynchroData synchroData);

    @PATCH("lang-reg/api/v1/synchro-histories/finish-synchro/{batch-number}")
    Call<SynchroData> finishSynchro(
            @Path("batch-number") String batchNumber // Paramètre dans l'URL
    );

    @POST("lang-reg/api/v1/actors")
    Call<Void> createActor(
            @Body Object actorJson // JSON à envoyer dans le corps
    );
}
