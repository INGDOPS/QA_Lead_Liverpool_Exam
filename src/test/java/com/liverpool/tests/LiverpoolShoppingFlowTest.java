package com.liverpool.tests;

import com.liverpool.base.BaseTest;
import com.liverpool.pages.BagPage;
import com.liverpool.pages.HomePage;
import com.liverpool.pages.ProductDetailPage;
import com.liverpool.pages.SearchResultsPage;
import org.testng.annotations.Test;

public class LiverpoolShoppingFlowTest extends BaseTest {

    private static final String FIRST_SIZE_XPATH = "//*[@id='size-list-container']/li[1]";
    private static final String WARRANTY_NO_THANKS_XPATH = "//*[@id='waraanty_service-modal']/div/div/div[3]/div/button[1]";
    private static final String XBOX_NO_THANKS_XPATH = "//*[@id='nothanks']";
    private static final String BAG_ICON_XPATH = "//*[@id='__next']/header/div[3]/div[2]/div/div/div/div[6]/div[2]/button/i";
    private static final String CHECKOUT_BUTTON_XPATH = "//*[@id='__next']/main/section/div[6]/div[2]/div/div/div[3]/div[1]/button";

    @Test(description = "E2E Liverpool: agregar botas, mocasines, perfumes, Lenovo, Sony y Xbox a bolsa y comprar")
    public void shouldAddProductsToBagAndStartCheckout() {
        HomePage home = new HomePage(driver)
                .validateHomeLoaded();
        home.takeScreenshot("01_homepage");

        home.search("zapatos para hombre")
                .validateResultsLoaded();
        home.takeScreenshot("02_busqueda_zapatos_para_hombre");

        home.goToBootsCategory()
                .validateResultsLoaded();
        home.takeScreenshot("03_categoria_botas");

        ProductDetailPage product = openFirstProductAndAddWithSize("04_botas_pdp", "05_botas_agregadas");

        product = searchOpenAndAddWithSize(home, "mocasines", "06_mocasines_resultados", "07_mocasines_pdp", "08_mocasines_agregados");

        product = searchOpenAndAddWithoutSize(home, "perfumes", "09_perfumes_resultados", "10_perfume_pdp", "11_perfume_agregado");

        product = searchOpenAndAddWithoutSize(home, "computadora lenovo", "12_lenovo_resultados", "13_lenovo_pdp", "14_lenovo_agregada");

        product = searchOpenAndAddWithoutSize(home, "pantalla sony", "15_sony_resultados", "16_sony_pdp", "17_sony_agregada");
        product.clickNoThanksByXpathIfPresent(WARRANTY_NO_THANKS_XPATH);
        product.takeScreenshot("18_sony_no_gracias_garantia");

        SearchResultsPage xboxResults = home.search("xbox consolas")
                .validateResultsLoaded();
        home.takeScreenshot("19_xbox_resultados");
        product = xboxResults.openFirstProduct()
                .validateProductPageLoaded()
                .clickNoThanksByXpathIfPresent(XBOX_NO_THANKS_XPATH)
                .addToBag();
        product.takeScreenshot("20_xbox_agregada");

        BagPage bag = new BagPage(driver)
                .openBagByXpath(BAG_ICON_XPATH);
        bag.takeScreenshot("21_bolsa_con_productos");

        bag.clickCheckoutByXpath(CHECKOUT_BUTTON_XPATH);
        bag.takeScreenshot("22_checkout_comprar_ahora");
    }

    private ProductDetailPage openFirstProductAndAddWithSize(String pdpScreenshot, String addedScreenshot) {
        ProductDetailPage product = new SearchResultsPage(driver)
                .openFirstProduct()
                .validateProductPageLoaded();
        product.takeScreenshot(pdpScreenshot);
        product.selectSizeByXpath(FIRST_SIZE_XPATH)
                .addToBag();
        product.takeScreenshot(addedScreenshot);
        return product;
    }

    private ProductDetailPage searchOpenAndAddWithSize(HomePage home, String productName, String resultsScreenshot, String pdpScreenshot, String addedScreenshot) {
        SearchResultsPage results = home.search(productName)
                .validateResultsLoaded();
        home.takeScreenshot(resultsScreenshot);
        ProductDetailPage product = results.openFirstProduct()
                .validateProductPageLoaded();
        product.takeScreenshot(pdpScreenshot);
        product.selectSizeByXpath(FIRST_SIZE_XPATH)
                .addToBag();
        product.takeScreenshot(addedScreenshot);
        return product;
    }

    private ProductDetailPage searchOpenAndAddWithoutSize(HomePage home, String productName, String resultsScreenshot, String pdpScreenshot, String addedScreenshot) {
        SearchResultsPage results = home.search(productName)
                .validateResultsLoaded();
        home.takeScreenshot(resultsScreenshot);
        ProductDetailPage product = results.openFirstProduct()
                .validateProductPageLoaded();
        product.takeScreenshot(pdpScreenshot);
        product.addToBag();
        product.takeScreenshot(addedScreenshot);
        return product;
    }
}
