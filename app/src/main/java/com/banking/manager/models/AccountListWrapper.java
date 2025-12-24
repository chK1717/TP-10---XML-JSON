package com.banking.manager.models;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.ArrayList;
import java.util.List;

@Root(name = "List", strict = false)
public class AccountListWrapper {
    
    @ElementList(inline = true, required = false)
    private List<BankAccount> item;

    public AccountListWrapper() {
        this.item = new ArrayList<>();
    }

    public List<BankAccount> getItem() {
        return item;
    }

    public void setItem(List<BankAccount> item) {
        this.item = item;
    }
}
