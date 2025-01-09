package com.lesadrax.registrationclient.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "roles")
public class Role implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private long id;
    private String name;

    private String value;

    public Role(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Role role = (Role) obj;
        return value.equals(role.value); // Compare uniquement par code
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
