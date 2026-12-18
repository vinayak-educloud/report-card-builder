package com.example.pdfpoc;

public class DepartmentRow {
    private String department;
    private double target;
    private double achieved;
    private double performancePercentage;
    private int completed;
    private int pending;
    private int inProgress;

    public DepartmentRow() {}

    public DepartmentRow(String department, double target, double achieved, double performancePercentage, int completed, int pending, int inProgress) {
        this.department = department;
        this.target = target;
        this.achieved = achieved;
        this.performancePercentage = performancePercentage;
        this.completed = completed;
        this.pending = pending;
        this.inProgress = inProgress;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getTarget() {
        return target;
    }

    public void setTarget(double target) {
        this.target = target;
    }

    public double getAchieved() {
        return achieved;
    }

    public void setAchieved(double achieved) {
        this.achieved = achieved;
    }

    public double getPerformancePercentage() {
        return performancePercentage;
    }

    public void setPerformancePercentage(double performancePercentage) {
        this.performancePercentage = performancePercentage;
    }

    public int getCompleted() {
        return completed;
    }

    public void setCompleted(int completed) {
        this.completed = completed;
    }

    public int getPending() {
        return pending;
    }

    public void setPending(int pending) {
        this.pending = pending;
    }

    public int getInProgress() {
        return inProgress;
    }

    public void setInProgress(int inProgress) {
        this.inProgress = inProgress;
    }
}
