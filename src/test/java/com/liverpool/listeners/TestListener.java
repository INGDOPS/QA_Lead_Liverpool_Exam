package com.liverpool.listeners;

import com.liverpool.base.DriverFactory;
import com.liverpool.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            ScreenshotUtil.takeScreenshot(driver, "FAIL_LISTENER_" + result.getMethod().getMethodName());
        }
    }
}
