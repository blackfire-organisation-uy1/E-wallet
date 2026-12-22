package com.blackfire.model;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;

    // relation plusieurs transactions -> 1 compte envoyeur
    @ManyToOne
    @JoinColumn(name = "sender_id")
    private Account sender;

    // relation plusieurs transactions -> 1 compte récepteur
    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private Account receiver;

    private long amount;
    private String type;

    // constructeur vide
    public Transaction() {}

    //constructeur avec champ
    public Transaction(long id, Account sender,Account receiver, long amount, String type) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.type = type;
    }

    // getters et setters


    public long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount += amount;
    }

    public Account getReceiver() {
        return receiver;
    }

    public void setReceiver(Account receiver) {
        this.receiver = receiver;
    }

    public Account getSender() {
        return sender;
    }

    public void setSender(Account sender) {
        this.sender = sender;
    }
}
