package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportConfig {
    public static ExtentReports getReportObject(){
        String reportPath = System.getProperty("user.dir")+"//reports//index.html";
        // Ensure the reports directory exists before writing the report file
        new java.io.File(System.getProperty("user.dir") + "//reports").mkdirs();
        ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
        reporter.config().setReportName("Ecommerce Automation Results");
        reporter.config().setDocumentTitle("Test Results");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Ahmed Zahran");
        return extent;
    }

}
