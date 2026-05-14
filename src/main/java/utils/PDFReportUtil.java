package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class PDFReportUtil {

    public static void generatePDFReport(
            String testName,
            String status)
            throws IOException {

        String folderPath = "reports/pdf/";

        Files.createDirectories(Paths.get(folderPath));

        PDDocument document = new PDDocument();

        PDPage page = new PDPage();

        document.addPage(page);

        PDPageContentStream content =
                new PDPageContentStream(document, page);

        content.beginText();

        content.setFont(
                PDType1Font.HELVETICA_BOLD,
                18
        );

        content.newLineAtOffset(100, 700);

        content.showText("Selenium Automation Report");

        content.newLineAtOffset(0, -50);

        content.setFont(
                PDType1Font.HELVETICA,
                14
        );

        content.showText("Test Name: " + testName);

        content.newLineAtOffset(0, -30);

        content.showText("Status: " + status);

        content.endText();

        content.close();

        document.save(
                folderPath + testName + ".pdf"
        );

        document.close();

        System.out.println(
                "PDF Report Generated Successfully"
        );
    }
}