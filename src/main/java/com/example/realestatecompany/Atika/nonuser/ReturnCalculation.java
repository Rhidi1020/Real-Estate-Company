package com.example.realestatecompany.Atika.nonuser;

public class ReturnCalculation {
    private double amount;
    private double profit;
    private int period;

    public ReturnCalculation(double amount, double profit, int period) {
        this.amount = amount;
        this.profit = profit;
        this.period = period;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }

    public int getPeriod() {
        return period;
    }

    public void setPeriod(int period) {
        this.period = period;
    }

    @Override
    public String toString() {
        return "ReturnCalculation{" +
                "amount=" + amount +
                ", profit=" + profit +
                ", period=" + period +
                '}';
    }
}
