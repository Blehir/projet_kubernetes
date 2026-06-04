package com.user.user_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    public User() {}

    public User(String name, String email) {
        this.name  = name;
        this.email = email;
    }

    public Long   getId()            { return id; }
    public String getName()          { return name; }
    public String getEmail()         { return email; }
    public void   setId(Long id)     { this.id = id; }
    public void   setName(String n)  { this.name = n; }
    public void   setEmail(String e) { this.email = e; }
}