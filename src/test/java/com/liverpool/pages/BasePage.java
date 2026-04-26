package com.liverpool.pages;

import com.liverpool.utils.ConfigReader;
import com.liverpool.utils.ScreenshotUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final JavascriptExecutor js;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicitWait", 25)));
        this.js = (JavascriptExecutor) driver;
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected List<WebElement> visibleElements(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElements(locator);
    }

    protected void click(By locator) {
        WebElement element = clickable(locator);
        scrollIntoView(element);
        try {
            element.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String text) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected boolean isVisible(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void waitForUrlContains(String text) {
        wait.until(ExpectedConditions.urlContains(text));
    }

    protected void waitForPageReady() {
        wait.until(webDriver -> "complete".equals(js.executeScript("return document.readyState")));
    }

    protected void waitForDomStable() {
        waitForPageReady();
        wait.until(webDriver -> {
            Object activeRequests = js.executeScript(
                    "return (window.jQuery ? jQuery.active : 0) === 0"
            );
            return Boolean.TRUE.equals(activeRequests);
        });
    }

    protected void scrollIntoView(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", element);
    }

    protected void waitUntilGoneIfPresent(By locator, int seconds) {
        if (isPresent(locator)) {
            try {
                new WebDriverWait(driver, Duration.ofSeconds(seconds))
                        .ignoring(StaleElementReferenceException.class)
                        .until(ExpectedConditions.invisibilityOfElementLocated(locator));
            } catch (TimeoutException ignored) {
                // Some Liverpool modals animate or remain in DOM. Continue with guarded flow.
            }
        }
    }

    public void closePossiblePopups() {
        By[] possibleCloseButtons = new By[] {
                By.xpath("//button[contains(.,'Aceptar') or contains(.,'Entendido') or contains(.,'No gracias') or contains(.,'Cerrar') or contains(.,'Más tarde') or contains(.,'Mas tarde')]"),
                By.cssSelector("button[aria-label*='Cerrar'], button[aria-label*='close'], .close, [class*='close']")
        };

        for (By selector : possibleCloseButtons) {
            try {
                List<WebElement> elements = driver.findElements(selector);
                for (WebElement element : elements) {
                    if (element.isDisplayed() && element.isEnabled()) {
                        scrollIntoView(element);
                        try {
                            element.click();
                        } catch (Exception e) {
                            js.executeScript("arguments[0].click();", element);
                        }
                        waitForPageReady();
                        return;
                    }
                }
            } catch (Exception ignored) {
                // Non-blocking popup handling.
            }
        }
    }

    public Path takeScreenshot(String name) {
        return ScreenshotUtil.takeScreenshot(driver, name);
    }
}
