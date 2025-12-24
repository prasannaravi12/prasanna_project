package com.hcl.app.Entity;

import jakarta.persistence.*; // or javax.persistence depending on Spring Boot version

@Entity
@Table(name = "account1")
public class Account1 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer balance;

    // constructors
    public Account1() {}
    public Account1(String name, Integer balance) {
        this.name = name;
        this.balance = balance;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getBalance() { return balance; }
    public void setBalance(Integer balance) { this.balance = balance; }
}