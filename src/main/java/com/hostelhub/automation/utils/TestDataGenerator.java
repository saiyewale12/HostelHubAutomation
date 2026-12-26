package com.hostelhub.automation.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Generates unique, realistic test data and temporary legal document fixtures
 * for positive end-to-end Sign Up & Owner Onboarding flows.
 */
public final class TestDataGenerator {

    private TestDataGenerator() {
    }

    public static String uniqueEmail(String prefix) {
        return prefix + "." + System.currentTimeMillis() + "." + ThreadLocalRandom.current().nextInt(100, 999) + "@gmail.com";
    }

    public static String uniqueIndianMobile() {
        long suffix = ThreadLocalRandom.current().nextLong(100_000_000L, 999_999_999L);
        return "9" + suffix;
    }

    public static String randomPanNumber() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        ThreadLocalRandom rand = ThreadLocalRandom.current();
        for (int i = 0; i < 5; i++) {
            sb.append(letters.charAt(rand.nextInt(letters.length())));
        }
        sb.append(rand.nextInt(1000, 9999));
        sb.append(letters.charAt(rand.nextInt(letters.length())));
        return sb.toString();
    }

    public static String uniquePropertyName(String prefix) {
        return prefix + " Residency " + (System.currentTimeMillis() % 100000);
    }

    public static String uniqueRoomNumber(String prefix) {
        int num = ThreadLocalRandom.current().nextInt(100, 999);
        return prefix + "-" + num + (System.currentTimeMillis() % 10);
    }

    public static String futureDate(int daysFromNow) {
        return LocalDate.now().plusDays(daysFromNow).format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /**
     * Writes a minimal valid PDF file for Owner Onboarding KYC upload testing.
     */
    public static Path createSampleLegalPdf() {
        try {
            Path tempFile = Files.createTempFile("hostelhub-qa-legal-doc-", ".pdf");
            String pdf = """
                    %PDF-1.4
                    1 0 obj << /Type /Catalog /Pages 2 0 R >> endobj
                    2 0 obj << /Type /Pages /Kids [3 0 R] /Count 1 >> endobj
                    3 0 obj << /Type /Page /Parent 2 0 R /MediaBox [0 0 300 144] /Contents 4 0 R >> endobj
                    4 0 obj << /Length 55 >> stream
                    BT /F1 12 Tf 20 80 Td (HostelHub QA Legal Doc) Tj ET
                    endstream endobj
                    xref
                    0 5
                    0000000000 65535 f 
                    0000000009 00000 n 
                    0000000058 00000 n 
                    0000000115 00000 n 
                    0000000202 00000 n 
                    trailer << /Size 5 /Root 1 0 R >>
                    startxref
                    307
                    %%EOF
                    """;
            Files.writeString(tempFile, pdf, StandardCharsets.US_ASCII);
            tempFile.toFile().deleteOnExit();
            return tempFile;
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to create sample legal PDF test fixture", ex);
        }
    }
}
