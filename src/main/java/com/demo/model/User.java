package com.demo.model;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int id;
    private final String name, email, contact, role;
    public User(int id, String name, String email, String contact, String role) {
        this.id=id; this.name=name; this.email=email; this.contact=contact; this.role=role;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }
    public String getRole() { return role; }
}
