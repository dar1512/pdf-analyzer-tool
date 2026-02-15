package com.darshan.pdfanalyzer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PdfAnalyzerTest {

    @Test
    void testInvalidFile() {
        PdfAnalyzer analyzer = new PdfAnalyzer();

        assertThrows(Exception.class, () -> {
            analyzer.getPageCount("wrongfile.pdf");
        });
    }
}
