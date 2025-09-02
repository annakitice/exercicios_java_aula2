package com.academiadev.model;

import java.util.Objects;

public abstract class User {
    private final String name;
    private final String email; // único

    protected User(String name, String email) {
        this.name = Objects.requireNonNull(name);
        this.email = Objects.requireNonNull(email).toLowerCase();
    }

    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override public String toString() {
        return getClass().getSimpleName()+"{"+
                "name='"+name+'\''+
                ", email='"+email+'\''+
                '}';
    }
}