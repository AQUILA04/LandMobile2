package com.lesadrax.registrationclient.data.model;

import androidx.room.Entity;
import androidx.room.Ignore;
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
    private String role;
    private String tag;
    private String name;
    private boolean person;
    private boolean synced;

    @Ignore
    private boolean selected;



    @TypeConverters(Converters.class) // Link the TypeConverter
    private Map<String, FormValue> formValues;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPerson() {
        return person;
    }

    public void setPerson(boolean person) {
        this.person = person;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isSynced() {
        return synced;
    }

    public void setSynced(boolean synced) {
        this.synced = synced;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public Map<String, FormValue> getFormValues() {
        return formValues;
    }

    public void setFormValues(Map<String, FormValue> formValues) {
        this.formValues = formValues;
    }
}
