package com.example.pdfpoc;

public class KpiItem {
    private String label;
    private String value;
    private String change;
    private String comparison;
    private boolean isPositive;
    private String icon;

    public KpiItem() {}

    public KpiItem(String label, String value, String change, String comparison, boolean isPositive, String icon) {
        this.label = label;
        this.value = value;
        this.change = change;
        this.comparison = comparison;
        this.isPositive = isPositive;
        this.icon = icon;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getChange() {
        return change;
    }

    public void setChange(String change) {
        this.change = change;
    }

    public String getComparison() {
        return comparison;
    }

    public void setComparison(String comparison) {
        this.comparison = comparison;
    }

    public boolean isPositive() {
        return isPositive;
    }

    public void setPositive(boolean positive) {
        isPositive = positive;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
