package com.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
    private final By searchInput = By.cssSelector("#mainSearchbar, input[type='search'], input[placeholder*='Buscar'], input[aria-label*='Buscar']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage validateHomeLoaded() {
        waitForPageReady();
        closePossiblePopups();
        visible(searchInput);
        return this;
    }

    public SearchResultsPage search(String product) {
        closePossiblePopups();
        WebElement input = visible(searchInput);
        scrollIntoView(input);
        input.clear();
        input.sendKeys(product);
        input.sendKeys(Keys.ENTER);
        waitForPageReady();
        return new SearchResultsPage(driver);
    }

    public SearchResultsPage goToBootsCategory() {
        driver.get("https://www.liverpool.com.mx/tienda/botas/cat5040005");
        waitForPageReady();
        closePossiblePopups();
        return new SearchResultsPage(driver);
    }
}
