package com.blackfire.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String Name;

    @Column(nullable = false,unique = true)
    private String Email;

    @Column(nullable = false)
    private String Password;

    @Column(nullable = false)
    private int Number;

    //relation 1 user -> many account
    @OneToMany(mappedBy ="user", cascade = CascadeType.ALL,orphanRemoval = true)
    private final List<Account> accounts = new ArrayList<>();


    //relation 1 user -> 1 admin
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;

    //constructor empty
    public Users() {
    }

    //constructor with champ

    public Users(String name, String email, String password, int number, Admin admin) {
        this.Name = name;
        this.Email = email;
        this.Password = password;
        this.Number = number;
        this.admin = admin;

    }

    // getters et setters

    public long getId() {
        return id;
    }

    public String getName() {
        return Name;
    }

    public String getEmail() {
        return Email;
    }

    public String getPassword() {
        return Password;
    }

    public int getNumber() {
        return Number;
    }

    public long getAdminId() {
        return admin.getId();
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public void setNumber(int number) {
        Number = number;
    }

    public void setId(long id) {
        
    }
}
