package com.blackfire.model;

import jakarta.persistence.*;

import java.util.List;


@Entity

public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy = "admin")
    private List<Users> users;

    // constructeur vide
    public Admin() {}

    // constructeur avec champ
    public Admin(long id, String name,List<Users> users, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.users = users;

    }

    // getters et setter


    public List<Users> getUsers() {
        return users;
    }

    public void setUsers(List<Users> users) {
        this.users = users;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getId() {
        return id;
    }

}
