package com.aavesearch.entity;

public class TokenHolder {
    private String address;
    private String balance;
    private Integer rank;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "TokenHolder{" +
                "address='" + address + '\'' +
                ", balance='" + balance + '\'' +
                ", rank=" + rank +
                '}';
    }
}
