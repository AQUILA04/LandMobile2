package com.lesadrax.registrationclient.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.lesadrax.registrationclient.data.repository.db.Converters;
import com.lesadrax.registrationclient.from.model.FormValue;

import java.io.Serializable;
import java.util.Map;

@Entity(tableName = "actors")
public class Actor implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private long id;
    private long task;

    private String role;
    private String name;

    @TypeConverters(Converters.class) // Link the TypeConverter
    private Map<String, FormValue> formValues;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getTask() {
        return task;
    }

    public void setTask(long task) {
        this.task = task;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Map<String, FormValue> getFormValues() {
        return formValues;
    }

    public void setFormValues(Map<String, FormValue> formValues) {
        this.formValues = formValues;
    }
}
