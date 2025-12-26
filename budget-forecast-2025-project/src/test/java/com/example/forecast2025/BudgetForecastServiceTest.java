package com.example.forecast2025;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BudgetForecastServiceTest {

    @Test
    void calculateForecastSummary_simple() {
        BudgetRecord record = new BudgetRecord(
                "IT",
                java.time.YearMonth.of(2024, 1),
                new BigDecimal("1000.00"),
                new BigDecimal("900.00")
        );

        BudgetForecastService service = new BudgetForecastService();
        ForecastSummary summary = service.calculateForecastSummary(
                Collections.singletonList(record),
                500,
                1500
        );

        assertEquals(new BigDecimal("1000.00"), summary.getTotalCurrentBudget());
        assertEquals(new BigDecimal("3000.00"), summary.getTotalForecastBudget());
    }
}
