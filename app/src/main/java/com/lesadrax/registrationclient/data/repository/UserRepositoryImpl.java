package com.lesadrax.registrationclient.data.repository;

import com.lesadrax.registrationclient.data.model.LoginRequest;
import com.lesadrax.registrationclient.data.model.UserEntity;
import com.lesadrax.registrationclient.data.network.ApiService;
import com.lesadrax.registrationclient.domain.repository.UserRepository;

public class UserRepositoryImpl implements UserRepository {
    private ApiService apiService;

    public UserRepositoryImpl(ApiService apiService) {
        this.apiService = apiService;
    }

    @Override
    public UserEntity login(String username, String password) {
        // Appel API synchronisé pour la simplicité (remplacer par asynchrone en pratique)
        LoginRequest request = new LoginRequest(username, password);
        try {
            return apiService.login(request).execute().body();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}