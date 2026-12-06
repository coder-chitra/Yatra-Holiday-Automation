package com.yatra.listeners;

import java.nio.file.Path;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.yatra.base.DriverFactory;
import com.yatra.utils.ScreenshotUtil;

/**
 * Logs test status and takes a screenshot automatically when a test fails.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println(">>> STARTED : " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(">>> PASSED  : " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println(">>> FAILED  : " + result.getMethod().getMethodName());
        Path shot = ScreenshotUtil.capture(DriverFactory.getDriver(), result.getMethod().getMethodName());
        if (shot != null) {
            System.out.println("    Screenshot: " + shot.toAbsolutePath());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(">>> SKIPPED : " + result.getMethod().getMethodName());
    }
}
