package com.banking.manager.models;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

@Root(name = "item", strict = false)
public class BankAccount {
    
    @Element(name = "id", required = false)
    private Long accountId;
    
    @Element(name = "solde")
    private double balance;
    
    @Element(name = "type")
    private String accountType;
    
    @Element(name = "dateCreation")
    private String creationDate;

    public BankAccount() {
        // Constructeur vide requis
    }

    public BankAccount(Long accountId, double balance, String accountType, String creationDate) {
        this.accountId = accountId;
        this.balance = balance;
        this.accountType = accountType;
        this.creationDate = creationDate;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountId=" + accountId +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                ", creationDate='" + creationDate + '\'' +
                '}';
    }
}
