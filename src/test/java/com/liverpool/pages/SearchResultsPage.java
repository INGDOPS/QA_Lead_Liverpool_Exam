package com.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class SearchResultsPage extends BasePage {
    private final By productLinks = By.cssSelector(
            "a[href*='/tienda/pdp/'], a[href*='/pdp/'], a[href*='skuid']"
    );

    private final By productCards = By.cssSelector(
            "li[class*='product'], div[class*='product'], article, .m-product__card, .product-card"
    );

    private final By emptyResultMessage = By.xpath(
            "//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'sin resultados') " +
            "or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'no encontramos') " +
            "or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'no se encontraron')]"
    );

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public SearchResultsPage validateResultsLoaded() {
        waitForPageReady();
        closePossiblePopups();

        boolean hasProductLinks = isVisible(productLinks, 20);
        boolean hasProductCards = isVisible(productCards, 5);
        boolean hasEmptyMessage = isVisible(emptyResultMessage, 3);

        Assert.assertTrue(
                hasProductLinks || hasProductCards || hasEmptyMessage,
                "La búsqueda debe mostrar productos o mensaje controlado de sin resultados. URL actual: " + driver.getCurrentUrl()
        );
        return this;
    }

    public ProductDetailPage openFirstProduct() {
        closePossiblePopups();
        List<WebElement> links = visibleElements(productLinks);
        Assert.assertFalse(links.isEmpty(), "No se encontró ningún producto clickeable en la página: " + driver.getCurrentUrl());
        WebElement firstProduct = links.get(0);
        scrollIntoView(firstProduct);
        try {
            firstProduct.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", firstProduct);
        }
        waitForPageReady();
        return new ProductDetailPage(driver);
    }
}
