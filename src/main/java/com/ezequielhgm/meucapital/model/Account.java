package com.ezequielhgm.meucapital.model;

import java.math.BigDecimal;

public class Account {
    private Long id;
    private String name;
    private AccountType type;
    private BigDecimal initialBalance;
    private boolean active = true;

    public Account(String name, AccountType type, BigDecimal initialBalance) {
        setName(name);
        this.type = type == null ? AccountType.WALLET : type;
        setInitialBalance(initialBalance);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Nome da conta é obrigatório!");
        }
        
        this.name = name.trim();
    }
    
    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    public BigDecimal getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(BigDecimal initialBalance) {
        if (initialBalance == null) {
            throw new IllegalArgumentException("Saldo inicial é obrigatório!");
        }
        
        this.initialBalance = initialBalance;
    }
    
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
