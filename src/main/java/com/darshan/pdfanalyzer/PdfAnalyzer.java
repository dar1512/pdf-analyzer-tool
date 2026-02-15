package com.darshan.pdfanalyzer;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PdfAnalyzer {

    public int getPageCount(String filePath) throws IOException {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            return document.getNumberOfPages();
        }
    }

    public String extractText(String filePath) throws IOException {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    public void saveTextToFile(String text, String outputPath) throws IOException {
        Files.writeString(Path.of(outputPath), text);
    }

    public void printMetadata(String filePath) throws IOException {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            var info = document.getDocumentInformation();
            System.out.println("Author: " + info.getAuthor());
            System.out.println("Title: " + info.getTitle());
            System.out.println("Creator: " + info.getCreator());
        }
    }

}
