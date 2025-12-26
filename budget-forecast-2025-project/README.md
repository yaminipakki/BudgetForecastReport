# Budget Forecast 2025 Project

This Maven Java 17 project takes an existing Excel workbook with
baseline budget data for 500 employees and generates a **2025 forecast**
for 1500 employees. It produces a PDF report with:

- A summary table showing current vs forecast totals
- A pie chart of forecasted expenses per cost center

## What the application does

When you run the JAR, it will:

1. Read `sample-data/financials_2024.xlsx` (baseline for 500 employees)
2. Aggregate budget by cost center for the baseline year
3. Apply a growth factor (1500 / 500 = 3.0x) to forecast 2025 expenses
4. Generate a PDF at `output/forecast_2025_report.pdf` containing:
   - Current total budget
   - Forecast total budget
   - Growth factor (e.g., 3.0x)
   - Growth percent (e.g., 200%)
   - A pie chart of forecasted spend by cost center

## Expected Excel format

The Excel workbook must have the following columns in the first sheet:

1. `Year` (numeric, e.g. 2024)
2. `Month` (numeric, 1-12)
3. `CostCenter` (string)
4. `Budget` (numeric)
5. `Actual` (numeric)

An example file is included at `sample-data/financials_2024.xlsx`.

## Build & Run

```bash
mvn clean package
java -jar target/budget-forecast-2025-project-1.0.0.jar
```

After running, check the `output` folder for `forecast_2025_report.pdf`.
