package by.emall.steps;

import by.emall.pages.ProductsPage;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.*;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
public class ProductsSteps extends BaseSteps{

    private final ProductsPage productsPage;

    public ProductsSteps(WebDriver driver) {
        super(driver);
        productsPage = new ProductsPage(driver);
    }

    public void goToNextPage() {
        if (hasNextPage()) {
            log.info("Go to next page.");
            productsPage.getNextPageButton().click();
        }
    }

    private boolean hasNextPage() {
        log.info("Is the \"Next page\" button displayed?");
        try {
            WebElement next = productsPage.getNextPageButton();
            return next.isDisplayed() && next.isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    @Step("Click sort button.")
    public void clickSortButton() {
        log.info("Click sort button.");
        productsPage.getSortButton().click();
    }

    @Step("Choose asc price.")
    public void chooseAscPrice() {
        log.info("Choose asc price.");
        productsPage.getSortByAsc().click();
        waitForListChange(productsPage.getProductNames(), firstProductName());
    }

    @Step("Choose desc price.")
    public void chooseDescPrice() {
        log.info("Choose desc price.");
        productsPage.getSortByDesc().click();
        waitForListChange(productsPage.getProductNames(), firstProductName());
    }

    @Step("Open \"Grocery products\".")
    public void hoverCatGroceryProducts() {
        log.info("Open \"Grocery products\".");
        new Actions(driver).moveToElement(productsPage.getSectionProducts()).perform();
    }

    @Step("Go to \"Condensed milk\".")
    public void goToPosCondensedMilk() {
        log.info("Go to \"Condensed milk\".");
        productsPage.getCondensedMilkLink().click();
    }

    private String firstProductName() {
        return productsPage.getProductNames().isEmpty()
                ? ""
                : productsPage.getProductNames().get(0).getText().trim();
    }

    @Step("Collect all prices (from all pages).")
    private List<Double> collectAllPrices() {
        List<Double> prices = new ArrayList<>();
        int a = 0;
        while (true) {
            int startSize = prices.size();
            try {
                for (WebElement productPrice : productsPage.getProductPrices()) {
                    prices.add(parsePrice(getOwnText(productPrice)));
                    a++;
                }
            } catch (StaleElementReferenceException e) {
                prices.subList(startSize, prices.size()).clear();
                continue;
            }
            if (!hasNextPage()) {
                break;
            }
            String firstNameBefore = firstProductName();
            goToNextPage();
            waitForListChange(productsPage.getProductNames(), firstNameBefore);
        }
        Assert.assertEquals(a, Integer.parseInt(productsPage.getCountOfProducts().getText().split(" ")[0]));
        return prices;
    }

    @Step("Verify sorting by prices Asc.")
    public void verifySortByPriceAsc() {
        log.info("Verify sorting by prices Asc.");
        List<Double> prices = collectAllPrices();
        checkSortPrice(prices, true);
    }

    @Step("Verify sorting by prices Desc.")
    public void verifySortByPriceDesc() {
        log.info("Verify sorting by prices Desc.");
        List<Double> prices = collectAllPrices();
        checkSortPrice(prices, false);
    }

    @Step("Check sorting by prices (Asc/Desc).")
    private void checkSortPrice(List<Double> prices, boolean ascending) {
        for (int i = 1; i < prices.size(); i++) {
            Double prev = prices.get(i - 1);
            Double curr = prices.get(i);
            if (ascending) {
                Assert.assertTrue(prev <= curr);
            } else {
                Assert.assertTrue(prev >= curr);
            }
        }
    }

    @Step("Add products to cart (and collect to Map<String name, String price> addedProducts from products page).")
    public void addProductsToCart(int productsQuantity) {
        log.info("Add products to cart.");
        addedProducts.clear();
        for (int i = 0; i < productsQuantity; i++) {
            String name = productsPage.getProductNames().get(i).getText();
            String price = productsPage.getProductPrices().get(i).getText();
            productsPage.getAddToCartButton().get(i).click();
            addedProducts.put(name, price);
        }
    }

    private final Map<String, String> addedProducts = new LinkedHashMap<>();

    public Map<String, String> getAddedProducts() {
        return addedProducts;
    }
}