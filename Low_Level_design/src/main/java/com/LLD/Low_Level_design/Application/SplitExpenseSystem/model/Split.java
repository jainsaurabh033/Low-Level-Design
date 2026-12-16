package com.LLD.Low_Level_design.Application.SplitExpenseSystem.model;

import java.math.BigDecimal;

public class Split {
    private final User user;
    private final BigDecimal amount;

    public Split(User user, BigDecimal amount){
        if(amount == null || amount.signum() < 0){
            throw new IllegalArgumentException("Amount must be non-negative and not null");
        }

        this.user = user;
        this.amount = amount;
    }

    public User getUser(){
        return user;
    }

    public BigDecimal getAmount(){
        return amount;
    }
}
