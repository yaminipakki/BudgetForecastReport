package com.example.forecast2025;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.Image;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.ChartUtils;
import org.jfree.data.general.DefaultPieDataset;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class PdfForecastReportService {

    public void createPdfReport(ForecastSummary summary, Path outputFile) throws Exception {
        Files.createDirectories(outputFile.getParent());

        byte[] chartBytes = generatePieChart(summary);

        try (FileOutputStream fos = new FileOutputStream(outputFile.toFile())) {
            Document document = new Document();
            PdfWriter.getInstance(document, fos);
            document.open();

            Font headerFont = new Font(Font.HELVETICA, 16, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 12, Font.NORMAL);

            document.add(new Paragraph("2025 Forecasted Expenses", headerFont));
            document.add(new Paragraph(" ", normalFont));

            PdfPTable table = new PdfPTable(2);
            table.setWidths(new float[]{2f, 2f});
            table.addCell("Total Current Budget (for baseline employees)");
            table.addCell(summary.getTotalCurrentBudget().toPlainString());
            table.addCell("Total Forecast Budget (for 2025)");
            table.addCell(summary.getTotalForecastBudget().toPlainString());
            table.addCell("Growth Factor");
            table.addCell(summary.getGrowthFactor().toPlainString() + "x");
            table.addCell("Growth Percent");
            table.addCell(summary.getGrowthPercent().toPlainString() + " %");
            document.add(table);

            document.add(new Paragraph(" ", normalFont));
            document.add(new Paragraph("Forecasted Expenses by Cost Center (2025)", normalFont));
            document.add(new Paragraph(" ", normalFont));

            Image img = Image.getInstance(chartBytes);
            img.scaleToFit(500, 400);
            document.add(img);

            document.close();
        }
    }

    private byte[] generatePieChart(ForecastSummary summary) throws IOException {
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        for (Map.Entry<String, BigDecimal> entry : summary.getForecastByCostCenter().entrySet()) {
            dataset.setValue(entry.getKey(), entry.getValue());
        }

        JFreeChart chart = ChartFactory.createPieChart(
                "2025 Forecasted Expenses by Cost Center",
                dataset,
                true,
                true,
                false
        );

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ChartUtils.writeChartAsPNG(baos, chart, 800, 600);
        baos.flush();
        return baos.toByteArray();
    }
}