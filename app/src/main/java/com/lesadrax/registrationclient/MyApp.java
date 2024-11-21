package com.lesadrax.registrationclient;

import android.app.Application;
import android.os.AsyncTask;

import androidx.room.Room;

import com.lesadrax.registrationclient.data.model.Task;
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

        AsyncTask.execute(() -> {
            if (getDatabase().taskDao().getAllTasks().isEmpty()) {
                Task t1 = new Task();
                Task t2 = new Task();
                Task t3 = new Task();
                Task t4 = new Task();
                t1.setName("#00034");
                t2.setName("#00035");
                t3.setName("#00036");
                t4.setName("#00037");

                getDatabase().taskDao().insertTask(t1);
                getDatabase().taskDao().insertTask(t2);
                getDatabase().taskDao().insertTask(t3);
                getDatabase().taskDao().insertTask(t4);
            }
        });

    }


}
