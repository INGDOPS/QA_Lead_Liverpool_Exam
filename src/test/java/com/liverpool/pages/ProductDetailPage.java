package com.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class ProductDetailPage extends BasePage {

    private final By addToBagButton = By.xpath(
            "//button[contains(.,'Agregar a mi bolsa') or contains(.,'Agregar a la bolsa') or contains(.,'Agregar')]"
    );

    private final By productPageSignal = By.xpath(
            "//button[contains(.,'Agregar')] | //*[@id='size-list-container']"
    );

    private final By sizeSectionTitle = By.xpath(
            "//*[@id='__next']/div[1]/section[1]/div/main/div[3]/div[7]/div[1]/h3"
    );

    private final By firstSizeButton = By.xpath(
            "//*[@id='size-list-container']/li[1]/button"
    );

    private final By availableSizeButtons = By.cssSelector(
            "#size-list-container button[data-skuid], #size-list-container li button"
    );

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public ProductDetailPage validateProductPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productPageSignal));
        return this;
    }

    public ProductDetailPage selectSizeWithScroll() {
        try {
            scrollUntilElementIsVisible(sizeSectionTitle, 8);

            WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(sizeSectionTitle));
            scrollToElement(title);

            WebElement size = wait.until(ExpectedConditions.elementToBeClickable(firstSizeButton));
            scrollToElement(size);
            safeClick(size);

            System.out.println("Talla seleccionada correctamente con XPath: " + firstSizeButton);
        } catch (Exception e) {
            System.out.println("No se pudo seleccionar la talla con XPath principal. Intentando fallback dinámico.");
            selectFirstAvailableSize();
        }

        return this;
    }

    public ProductDetailPage selectSizeByXpath(String xpath) {
        try {
            By customSize = By.xpath(xpath);

            scrollUntilElementIsVisible(sizeSectionTitle, 8);

            WebElement size = wait.until(ExpectedConditions.elementToBeClickable(customSize));
            scrollToElement(size);
            safeClick(size);

            System.out.println("Talla seleccionada por XPath: " + xpath);
        } catch (Exception e) {
            System.out.println("No se pudo seleccionar talla por XPath. Intentando selección con scroll.");
            selectSizeWithScroll();
        }

        return this;
    }

    public ProductDetailPage selectFirstAvailableSize() {
        try {
            scrollUntilElementIsVisible(availableSizeButtons, 8);

            List<WebElement> sizes = driver.findElements(availableSizeButtons);

            for (WebElement size : sizes) {
                if (size.isDisplayed() && size.isEnabled()) {
                    scrollToElement(size);
                    safeClick(size);
                    System.out.println("Talla disponible seleccionada: " + size.getText());
                    return this;
                }
            }

            System.out.println("No se encontraron tallas disponibles.");
        } catch (Exception e) {
            System.out.println("Producto sin tallas visibles o no requiere talla.");
        }

        return this;
    }

    public ProductDetailPage selectSpecificSize(String sizeText) {
        try {
            By specificSize = By.xpath(
                    "//*[@id='size-list-container']//button[contains(normalize-space(),'" + sizeText + "')]"
            );

            scrollUntilElementIsVisible(sizeSectionTitle, 8);

            WebElement size = wait.until(ExpectedConditions.elementToBeClickable(specificSize));
            scrollToElement(size);
            safeClick(size);

            System.out.println("Talla seleccionada: " + sizeText);
        } catch (Exception e) {
            System.out.println("No se encontró la talla: " + sizeText + ". Intentando primera talla disponible.");
            selectFirstAvailableSize();
        }

        return this;
    }

    public ProductDetailPage addToBag() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addToBagButton));
        scrollToElement(button);
        safeClick(button);
        waitForPageReady();
        return this;
    }

    public ProductDetailPage clickNoThanksByXpathIfPresent(String xpath) {
        try {
            WebElement element = new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));

            scrollToElement(element);
            safeClick(element);

            System.out.println("Click en No gracias: " + xpath);
        } catch (Exception ignored) {
            System.out.println("Modal opcional no presente: " + xpath);
        }

        return this;
    }

    private void scrollUntilElementIsVisible(By locator, int maxScrolls) {
        for (int i = 0; i < maxScrolls; i++) {
            if (!driver.findElements(locator).isEmpty()) {
                try {
                    WebElement element = driver.findElement(locator);
                    if (element.isDisplayed()) {
                        return;
                    }
                } catch (Exception ignored) {
                }
            }

            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
        }
    }

    private void safeClick(WebElement element) {
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );
    }
}