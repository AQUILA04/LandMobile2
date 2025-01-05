package com.lesadrax.registrationclient.sessionManager;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "user_session"; // Nom du fichier SharedPreferences
    private static final String KEY_ACCESS_TOKEN = "accessToken"; // Clé pour stocker l'accessToken

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    /**
     * Enregistrer l'accessToken dans SharedPreferences.
     *
     * @param accessToken Le token d'accès à enregistrer
     */
    public void saveAccessToken(String accessToken) {
        editor.putString(KEY_ACCESS_TOKEN, accessToken);
        editor.apply(); // Sauvegarde les modifications de manière asynchrone
    }

    /**
     * Récupérer l'accessToken depuis SharedPreferences.
     *
     * @return L'accessToken enregistré, ou null s'il n'existe pas
     */
    public String getAccessToken() {
        return sharedPreferences.getString(KEY_ACCESS_TOKEN, null);
    }

    /**
     * Supprimer l'accessToken de SharedPreferences (exemple : pour déconnexion).
     */
    public void clearAccessToken() {
        editor.remove(KEY_ACCESS_TOKEN);
        editor.apply(); // Sauvegarde les modifications
    }

    /**
     * Vérifie si un accessToken est enregistré.
     *
     * @return true si un accessToken existe, sinon false
     */
    public boolean isLoggedIn() {
        return getAccessToken() != null;
    }
}
