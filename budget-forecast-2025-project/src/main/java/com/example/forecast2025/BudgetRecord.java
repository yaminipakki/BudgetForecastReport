package com.example.forecast2025;

import java.math.BigDecimal;
import java.time.YearMonth;


public class BudgetRecord {

    private final String costCenter;
    private final YearMonth period;
    private final BigDecimal budget;
    private final BigDecimal actual;

    public BudgetRecord(String costCenter, YearMonth period, BigDecimal budget, BigDecimal actual) {
        this.costCenter = costCenter;
        this.period = period;
        this.budget = budget;
        this.actual = actual;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public YearMonth getPeriod() {
        return period;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public BigDecimal getActual() {
        return actual;
    }
}
