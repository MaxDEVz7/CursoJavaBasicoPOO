package Exceptions.ExercicioAccountLimitWithDraw.Entities;

import Exceptions.ExercicioAccountLimitWithDraw.Entities.Exceptions.ValueWithDrawException;

public class Account {

    private Integer number;
    private String holder;
    private Double balance;
    private Double withDrawLimit;

    public Account(Integer number, String holder, Double balance, Double withDrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withDrawLimit = withDrawLimit;
    }

    public void deposit(Double amount){
        balance += amount;
    }

    public void withdraw(Double amount){
        if (amount > this.withDrawLimit){
            throw new ValueWithDrawException("O valor da tentativa de saque é maior que o limite de sque da conta.");
        }
        if (amount > this.balance){
            throw new ValueWithDrawException("Saldo insuficiente para a operação.");
        }

        balance -= amount;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getWithDrawLimit() {
        return withDrawLimit;
    }

    public void setWithDrawLimit(Double withDrawLimit) {
        this.withDrawLimit = withDrawLimit;
    }
}
