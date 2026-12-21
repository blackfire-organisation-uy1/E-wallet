package com.blackfire.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.CascadeType;
import org.springframework.data.annotation.Id;

import javax.annotation.processing.Generated;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;

    //relation 1 une transaction -> un compte envoyeur
    @OneToOne(mappedBy = "transaction",cascade = CascadeType.ALL,orphanRemoval = true)
    private long sender;

    //relation 1 transaction -> 1 compte recepteur
    private long receiver;

    private long amount;
    private String type;

    // constructeur vide
    public Transaction() {}

    //constructeur avec champ
    public Transaction(long id, long sender, long receiver, long amount, String type) {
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

    public long getReceiver() {
        return receiver;
    }

    public void setReceiver(long receiver) {
        this.receiver = receiver;
    }

    public long getSender() {
        return sender;
    }

    public void setSender(long sender) {
        this.sender = sender;
    }
}
