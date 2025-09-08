package com.expenseTracker.model;

public enum ExpenseCategory {
    FOOD("Food and dining",15000),
    TRAVEL("Travel and commute",4000),
    RENT("House Rent",15000),
    ENTERTAINMENT("Outdoor activities",2000),
    BILLS("All Monthly Bills",4000),
    OTHERS("Any other needs",4000);

private final String displayName;
private final int defautMonthlyLimit;

    ExpenseCategory(String displayName, int defautMonthlyLimit) {
        this.displayName = displayName;
        this.defautMonthlyLimit = defautMonthlyLimit;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getDefautMonthlyLimit() {
        return defautMonthlyLimit;
    }
}
