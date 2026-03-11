package com.automationexercise.Utils;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public final class ExtentManager {

    private ExtentManager() {}

    private static final ThreadLocal<ExtentReports> EXTENT_TL = new ThreadLocal<>();
    private static final ThreadLocal<ExtentTest>    TEST_TL   = new ThreadLocal<>();

   
    public static void startPerTestReport(String reportsDir, String testName) {
        try {
            Files.createDirectories(Path.of(reportsDir));
            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String safe = testName.replaceAll("[^a-zA-Z0-9-_\\.]", "_");
            String filePath = reportsDir + "/" + safe + "_" + ts + ".html";

            // v2 constructor: path + overwrite
            ExtentReports extent = new ExtentReports(filePath, true);
            EXTENT_TL.set(extent);

            // v2: start a test node
            ExtentTest test = extent.startTest(testName);
            TEST_TL.set(test);

        } catch (Exception e) {
            throw new RuntimeException("Failed to start per-test Extent v2 report for: " + testName, e);
        }
    }

    public static ExtentReports extent() {
        return EXTENT_TL.get();
    }

    public static ExtentTest getTest() {
        return TEST_TL.get();
    }

    
    public static void endPerTestReport() {
        ExtentReports extent = EXTENT_TL.get();
        ExtentTest test = TEST_TL.get();

        if (extent != null && test != null) {
            extent.endTest(test);  // v2 API
            extent.flush();        // write to file
            extent.close();        // v2 supports close()
        }
        TEST_TL.remove();
        EXTENT_TL.remove();
    }
}