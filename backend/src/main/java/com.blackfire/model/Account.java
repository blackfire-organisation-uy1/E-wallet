package com.blackfire.model;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long balance;

    @Column(nullable = false)
    private int pin;

    // relation 1 account -> 1 user
    @ManyToOne
    @JoinColumn(name ="user_id")
    private Users user;

    //constructor vide
    public Account() {

    }

    //constructor with champs

    public Account (long id, Users user, long balance, int pin) {
        this.id = id;
        this.user = user;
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
        return user.getId();
    }

    // setters


    public void setBalance(long balance) {
        this.balance = balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
}
