package com.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class BagPage extends BasePage {
    private final By bagPageSignal = By.xpath(
            "//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'mi bolsa') " +
            "or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'resumen de compra') " +
            "or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'comprar')]"
    );

    public BagPage(WebDriver driver) {
        super(driver);
    }

    public BagPage openBagByXpath(String bagXpath) {
        closePossiblePopups();
        click(By.xpath(bagXpath));
        waitForPageReady();
        Assert.assertTrue(isVisible(bagPageSignal, 20), "No cargó la página de bolsa correctamente.");
        return this;
    }

    public BagPage clickCheckoutByXpath(String checkoutXpath) {
        closePossiblePopups();
        click(By.xpath(checkoutXpath));
        waitForPageReady();
        return this;
    }
}
