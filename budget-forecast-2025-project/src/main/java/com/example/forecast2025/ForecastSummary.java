package com.example.forecast2025;

import java.math.BigDecimal;
import java.util.Map;

public class ForecastSummary {

    private final BigDecimal totalCurrentBudget;
    private final BigDecimal totalForecastBudget;
    private final BigDecimal growthFactor;
    private final BigDecimal growthPercent;
    private final Map<String, BigDecimal> forecastByCostCenter;

    public ForecastSummary(BigDecimal totalCurrentBudget,
                           BigDecimal totalForecastBudget,
                           BigDecimal growthFactor,
                           BigDecimal growthPercent,
                           Map<String, BigDecimal> forecastByCostCenter) {
        this.totalCurrentBudget = totalCurrentBudget;
        this.totalForecastBudget = totalForecastBudget;
        this.growthFactor = growthFactor;
        this.growthPercent = growthPercent;
        this.forecastByCostCenter = forecastByCostCenter;
    }

    public BigDecimal getTotalCurrentBudget() {
        return totalCurrentBudget;
    }

    public BigDecimal getTotalForecastBudget() {
        return totalForecastBudget;
    }

    public BigDecimal getGrowthFactor() {
        return growthFactor;
    }

    public BigDecimal getGrowthPercent() {
        return growthPercent;
    }

    public Map<String, BigDecimal> getForecastByCostCenter() {
        return forecastByCostCenter;
    }
}
