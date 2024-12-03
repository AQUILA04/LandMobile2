package com.lesadrax.registrationclient;

import android.app.Application;
import android.os.AsyncTask;

import androidx.room.Room;

import com.lesadrax.registrationclient.data.repository.db.AppDatabase;

public class MyApp extends Application {

    private static AppDatabase database;

    public static AppDatabase getDatabase() {
        return database;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        database = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "database")
                .fallbackToDestructiveMigration()
                .build();

//        AsyncTask.execute(() -> {
//            if (getDatabase().taskDao().getAllTasks().isEmpty()) {
//
//            }
//        });

    }


}
