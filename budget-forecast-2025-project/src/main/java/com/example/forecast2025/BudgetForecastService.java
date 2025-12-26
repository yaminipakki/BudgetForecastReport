package com.example.forecast2025;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.YearMonth;
import java.util.*;

public class BudgetForecastService {

    public List<BudgetRecord> loadFromExcel(Path inputFile) throws IOException {
        List<BudgetRecord> result = new ArrayList<>();

        if (!Files.exists(inputFile)) {
            throw new IOException("Input file does not exist: " + inputFile.toAbsolutePath());
        }

        try (InputStream in = Files.newInputStream(inputFile);
             XSSFWorkbook workbook = new XSSFWorkbook(in)) {

            XSSFSheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            if (rowIterator.hasNext()) {
                rowIterator.next();
            }

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                if (row == null) continue;

                Cell yearCell = row.getCell(0);
                Cell monthCell = row.getCell(1);
                Cell costCenterCell = row.getCell(2);

                if (yearCell == null || monthCell == null || costCenterCell == null) {
                    continue;
                }

                int year = (int) yearCell.getNumericCellValue();
                int month = (int) monthCell.getNumericCellValue();
                String costCenter = costCenterCell.getStringCellValue().trim();

                if (costCenter.isEmpty()) {
                    continue;
                }

                BigDecimal budget = getDecimalCellValue(row.getCell(3));
                BigDecimal actual = getDecimalCellValue(row.getCell(4));

                BudgetRecord record = new BudgetRecord(
                        costCenter,
                        YearMonth.of(year, month),
                        budget,
                        actual
                );
                result.add(record);
            }
        }

        return result;
    }

    private BigDecimal getDecimalCellValue(Cell cell) {
        if (cell == null) {
            return BigDecimal.ZERO;
        }
        switch (cell.getCellType()) {
            case NUMERIC:
                return BigDecimal.valueOf(cell.getNumericCellValue());
            case STRING:
                String text = cell.getStringCellValue().trim();
                if (text.isEmpty()) {
                    return BigDecimal.ZERO;
                }
                return new BigDecimal(text);
            default:
                return BigDecimal.ZERO;
        }
    }

    public ForecastSummary calculateForecastSummary(List<BudgetRecord> records,
                                                    int currentEmployees,
                                                    int targetEmployees) {
        if (currentEmployees <= 0) {
            throw new IllegalArgumentException("currentEmployees must be > 0");
        }

        BigDecimal growthFactor = BigDecimal.valueOf((double) targetEmployees / currentEmployees);
        BigDecimal growthPercent = growthFactor.subtract(BigDecimal.ONE)
                .multiply(BigDecimal.valueOf(100))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalCurrentBudget = BigDecimal.ZERO;
        Map<String, BigDecimal> currentByCostCenter = new LinkedHashMap<>();

        for (BudgetRecord record : records) {
            totalCurrentBudget = totalCurrentBudget.add(record.getBudget());

            currentByCostCenter.merge(
                    record.getCostCenter(),
                    record.getBudget(),
                    BigDecimal::add
            );
        }

        Map<String, BigDecimal> forecastByCostCenter = new LinkedHashMap<>();
        BigDecimal totalForecastBudget = BigDecimal.ZERO;

        for (Map.Entry<String, BigDecimal> entry : currentByCostCenter.entrySet()) {
            BigDecimal forecast = entry.getValue().multiply(growthFactor)
                    .setScale(2, RoundingMode.HALF_UP);
            forecastByCostCenter.put(entry.getKey(), forecast);
            totalForecastBudget = totalForecastBudget.add(forecast);
        }

        totalCurrentBudget = totalCurrentBudget.setScale(2, RoundingMode.HALF_UP);
        totalForecastBudget = totalForecastBudget.setScale(2, RoundingMode.HALF_UP);
        growthFactor = growthFactor.setScale(2, RoundingMode.HALF_UP);

        return new ForecastSummary(
                totalCurrentBudget,
                totalForecastBudget,
                growthFactor,
                growthPercent,
                forecastByCostCenter
        );
    }
}
