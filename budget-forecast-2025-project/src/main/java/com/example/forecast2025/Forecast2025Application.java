package com.example.forecast2025;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Forecast2025Application {

    public static void main(String[] args) {
        Path input = Paths.get("sample-data", "financials_2024.xlsx");
        Path output = Paths.get("output", "forecast_2025_report.pdf");

        int currentEmployees = 500;
        int targetEmployees = 1500;

        BudgetForecastService forecastService = new BudgetForecastService();
        PdfForecastReportService pdfService = new PdfForecastReportService();

        try {
            System.out.println("Reading baseline financials from: " + input.toAbsolutePath());
            List<BudgetRecord> records = forecastService.loadFromExcel(input);

            System.out.println("Calculating 2025 forecast for " + targetEmployees + " employees...");
            ForecastSummary summary = forecastService.calculateForecastSummary(
                    records, currentEmployees, targetEmployees);

            System.out.println("Generating 2025 forecast PDF at: " + output.toAbsolutePath());
            pdfService.createPdfReport(summary, output);

            System.out.println("Done.");
        } catch (Exception e) {
            System.err.println("Failed to generate 2025 forecast report: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
