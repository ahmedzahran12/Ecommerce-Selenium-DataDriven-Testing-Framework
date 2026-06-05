package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reporting.ExtentReportConfig;

import java.io.IOException;

public class Listeners extends BaseTest implements ITestListener {
    ThreadLocal <ExtentTest> extentTest = new ThreadLocal<>();
    ExtentReports extent = ExtentReportConfig.getReportObject();
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();


        Object[] params = result.getParameters();


        if (params.length > 0) {
            if (params[0] instanceof dtos.LoginData data) {
                testName = testName + " [" + data.getScenario() + "]";
            }
            else if (params[0] instanceof dtos.CheckoutData data) {
                testName = testName + " [" + data.getProduct() + "]";
            }
            else if (params[0] instanceof dtos.RegisterData data) {

                testName = testName + " [" + data.getScenario() + "]";
            }
        }


        ExtentTest test = extent.createTest(testName);
        extentTest.set(test);


        extentTest.get().log(Status.INFO, "Executing Scenario: " + testName);
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test passed");

    }
    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().fail(result.getThrowable());
        WebDriver driver = null;
        String testCaseName = result.getMethod().getMethodName();
        try{
            ThreadLocal<WebDriver> driverThreadLocal = (ThreadLocal<WebDriver>) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
            driver = driverThreadLocal.get();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        try{
            String path = getScreenShot(testCaseName, driver);
            extentTest.get().addScreenCaptureFromPath(path, testCaseName);
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (extentTest.get() == null) {
            ExtentTest test = extent.createTest(result.getMethod().getMethodName());
            extentTest.set(test);
        }
        extentTest.get().log(Status.SKIP, "Test Skipped");
        if (result.getThrowable() != null) {
            extentTest.get().skip(result.getThrowable());
        }
        WebDriver driver = null;
        String testCaseName = result.getMethod().getMethodName();
        try{
            ThreadLocal<WebDriver> driverThreadLocal = (ThreadLocal<WebDriver>) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
            driver = driverThreadLocal.get();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        try{
            String path = getScreenShot(testCaseName, driver);
            extentTest.get().addScreenCaptureFromPath(path, testCaseName);
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
