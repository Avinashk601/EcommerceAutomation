package com.saucedemo.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.saucedemo.base.BaseTest;
import com.saucedemo.utils.ExtentManager;
import com.saucedemo.utils.ScreenshotUtils;
import org.testng.*;

public class ExtentListener implements ITestListener, ISuiteListener {
    private static final ExtentReports extent = ExtentManager.getExtentReports();
    private static final ThreadLocal<ExtentTest> testNode = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return testNode.get();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        testNode.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testNode.get().log(Status.PASS, "Test scenario passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        testNode.get().log(Status.FAIL, "Test scenario failed: " + result.getThrowable());
        Object instance = result.getInstance();
        if (instance instanceof BaseTest baseTest && baseTest.getDriver() != null) {
            String screenshotPath = ScreenshotUtils.captureScreenshot(baseTest.getDriver(), result.getMethod().getMethodName());
            testNode.get().addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testNode.get().log(Status.SKIP, "Test scenario skipped");
    }

    @Override
    public void onFinish(ISuite suite) {
        extent.flush();
    }
}
