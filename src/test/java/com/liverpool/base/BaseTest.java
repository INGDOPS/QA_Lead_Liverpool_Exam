package com.liverpool.base;

import com.liverpool.utils.ConfigReader;
import com.liverpool.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.get("browser", "chrome");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless", "false"));
        baseUrl = ConfigReader.get("baseUrl", "https://www.liverpool.com.mx/tienda/home");
        driver = DriverFactory.initDriver(browser, headless);
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (!result.isSuccess() && driver != null) {
            ScreenshotUtil.takeScreenshot(driver, "FAIL_" + result.getMethod().getMethodName());
        }
        DriverFactory.quitDriver();
    }
}
