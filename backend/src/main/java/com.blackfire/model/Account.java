package com.blackfire.model;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long balance;
    private int pin;

    // relation 1 account -> 1 user
    @OneToOne(mappedBy ="account", cascade = CascadeType.ALL,orphanRemoval = true)
    private long IdUser;

    //constructor vide
    public Account() {

    }

    //constructor with champs

    public Account (long id, long idUser, long balance, int pin) {
        this.id = id;
        this.IdUser = idUser;
        this.balance = balance;
        this.pin = pin;
    }

    // getters


    public long getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }

    public long getId() {
        return id;
    }

    public long getIdUser() {
        return IdUser;
    }

    // setters


    public void setBalance(long balance) {
        this.balance = balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
}
