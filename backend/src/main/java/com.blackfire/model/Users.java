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
    private String name;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private String Password;

    @Column(nullable = false)
    private int Number;

    //relation 1 user -> many account
    @OneToMany(mappedBy ="user", cascade = CascadeType.ALL,orphanRemoval = true)
    private final List<Account> accounts = new ArrayList<>();


    //plusieurs utilisateurs peuvent etre associés a un admin
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;

    //constructor empty
    public Users() {
    }

    //constructor with champ

    public Users(String name, String email, String password, int number, Admin admin) {
        this.name = name;
        this.email = email;
        this.Password = password;
        this.Number = number;
        this.admin = admin;

    }

    // getters et setters

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.Password;
    }

    public int getNumber() {
        return this.Number;
    }

    public long getAdminId() {
        return (admin != null)?this.admin.getId(): -1;
    }

    public List<Account> getAccounts() {
        return this.accounts;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.Password = password;
    }

    public void setNumber(int number) {
        this.Number = number;
    }

    public void setId(long id) {
        this.id = id;
    }
}
