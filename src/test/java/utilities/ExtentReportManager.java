
package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports extent;
    public static ExtentTest test;

    // Initialize Extent Report
    public static void initReport() {

        ExtentSparkReporter spark =
                new ExtentSparkReporter("test-output/ExtentReport.html");

        extent = new ExtentReports();

        extent.attachReporter(spark);

        extent.setSystemInfo("Project Name", "Ecommerce SDET Automation");
        extent.setSystemInfo("Tester", "QA Engineer");
        extent.setSystemInfo("Environment", "QA");
    }

    // Log passed test
    public static void logPass(String message) {
        test.pass(message);
    }

    // Log failed test
    public static void logFail(String message) {
        test.fail(message);
    }

    // Log skipped test
    public static void logSkip(String message) {
        test.skip(message);
    }

    // Create test entry
    public static void createTest(String testName) {
        test = extent.createTest(testName);
    }

    // Save HTML report
    public static void flushReport() {
        extent.flush();
    }
}
