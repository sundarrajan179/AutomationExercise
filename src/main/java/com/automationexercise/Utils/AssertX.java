package com.automationexercise.Utils;

import com.relevantcodes.extentreports.LogStatus;
import org.testng.Assert;


public final class AssertX {
    private AssertX(){}

    public static void equals(String actual, String expected, String message) {
        try {
            if (ExtentManager.getTest() != null) {
                ExtentManager.getTest().log(LogStatus.INFO,
                        "Asserting: " + message +
                        "<br/>Expected: <b>" + expected + "</b>, Actual: <b>" + actual + "</b>");
            }
            Assert.assertEquals(actual, expected, message);
            if (ExtentManager.getTest() != null) {
                ExtentManager.getTest().log(LogStatus.PASS, "PASS — " + message);
            }
        } catch (AssertionError e) {
            if (ExtentManager.getTest() != null) {
                ExtentManager.getTest().log(LogStatus.FAIL, "FAIL — " + message + "<br/>" + e.getMessage());
            }
            throw e; // keep TestNG failure
        }
    }

    // Add more overloads as needed, e.g., boolean condition, ints, etc.
    public static void isTrue(boolean condition, String message) {
        try {
            if (ExtentManager.getTest() != null) {
                ExtentManager.getTest().log(LogStatus.INFO, "Asserting TRUE: " + message);
            }
            Assert.assertTrue(condition, message);
            if (ExtentManager.getTest() != null) {
                ExtentManager.getTest().log(LogStatus.PASS, "PASS — " + message);
            }
        } catch (AssertionError e) {
            if (ExtentManager.getTest() != null) {
                ExtentManager.getTest().log(LogStatus.FAIL, "FAIL — " + message + "<br/>" + e.getMessage());
            }
            throw e;
        }
    }
}