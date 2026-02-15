package com.darshan.pdfanalyzer;

public class Main {
    public static void main(String[] args) {
        PdfAnalyzer analyzer = new PdfAnalyzer();

        try {
            String pdfPath = "sample.pdf";

            if (!new java.io.File(pdfPath).exists()) {
                System.out.println("PDF file not found!");
                return;
            }

            int pages = analyzer.getPageCount(pdfPath);
            System.out.println("Pages: " + pages);

            analyzer.printMetadata(pdfPath);

            String text = analyzer.extractText(pdfPath);
            analyzer.saveTextToFile(text, "output.txt");

            System.out.println("Text extracted successfully!");
        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }

    }
}
