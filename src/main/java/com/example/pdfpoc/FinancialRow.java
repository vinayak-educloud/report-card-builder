package com.example.pdfpoc;

public class FinancialRow {
    private String month;
    private double revenue;
    private double expenses;
    private double profit;

    public FinancialRow() {}

    public FinancialRow(String month, double revenue, double expenses, double profit) {
        this.month = month;
        this.revenue = revenue;
        this.expenses = expenses;
        this.profit = profit;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public double getRevenue() {
        return revenue;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public double getExpenses() {
        return expenses;
    }

    public void setExpenses(double expenses) {
        this.expenses = expenses;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }
}
