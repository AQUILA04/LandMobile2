package com.lesadrax.registrationclient.data.repository.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.lesadrax.registrationclient.data.model.Actor;
import com.lesadrax.registrationclient.data.model.Operation;
import com.lesadrax.registrationclient.data.model.Task;
import com.lesadrax.registrationclient.data.repository.dao.ActorDao;
import com.lesadrax.registrationclient.data.repository.dao.OperationDao;
import com.lesadrax.registrationclient.data.repository.dao.TaskDao;

@Database(entities = {Task.class, Actor.class, Operation.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    public abstract TaskDao taskDao();
    public abstract ActorDao actorDao();
    public abstract OperationDao operationDao();
}
