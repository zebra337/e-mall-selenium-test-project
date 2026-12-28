package by.emall.steps;

import by.emall.pages.ProductsPage;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import java.time.Duration;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Log4j2
public class ProductsSteps extends BaseSteps {

    private final ProductsPage productsPage;

    public ProductsSteps(WebDriver driver) {
        super(driver);
        productsPage = new ProductsPage(driver);
    }

    @Step("Click show all button.")
    public void showAllSortingPosition() {
        log.info("Click show all button.");
        waitForClickable(productsPage.getShowAllButton());
        productsPage.getShowAllButton().click();
        waiter(Duration.ofSeconds(5)).until(d -> {
            try {
                return !productsPage.getShowAllButton().isDisplayed();
            } catch (NoSuchElementException | StaleElementReferenceException e) {
                return true;
            }
        });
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
        String firstNameBefore = firstProductName();
        productsPage.getSortByAsc().click();
        waitForListChange(productsPage.getProductNames(), firstNameBefore);
    }

    @Step("Choose desc price.")
    public void chooseDescPrice() {
        log.info("Choose desc price.");
        String firstNameBefore = firstProductName();
        productsPage.getSortByDesc().click();
        waitForListChange(productsPage.getProductNames(), firstNameBefore);
    }

    @Step("Open \"Grocery products\".")
    public void hoverCatGroceryProducts() {
        log.info("Open \"Grocery products\".");
        new Actions(driver).moveToElement(productsPage.getSectionProducts()).perform();
    }

    @Step("Open \"Auto products\".")
    public void hoverCatAutoProducts() {
        log.info("Open \"Auto products\".");
        new Actions(driver).moveToElement(productsPage.getSectionAuto()).perform();
    }

    @Step("Go to \"Tires\".")
    public void goToPosAllTires() {
        log.info("Go to \"Tires\".");
        productsPage.getTiresLink().click();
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
        int count = 0;
        while (true) {
            int startSize = prices.size();
            try {
                for (WebElement productPrice : productsPage.getProductPrices()) {
                    prices.add(parsePrice(getOwnText(productPrice)));
                    count++;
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
        Assert.assertEquals(count, Integer.parseInt(productsPage.getCountOfProducts().getText().split(" ")[0]));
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

    @Step("Choose size of tire (from JSON).")
    public void chooseSizeOfTire(String sizeXPath) {
        log.info("Choose size of tire (from JSON).");
        String firstNameBefore = firstProductName();
        WebElement sizeElement = driver.findElement(By.xpath(sizeXPath));
        waitForClickable(sizeElement);
        sizeElement.click();
        waitForListChange(productsPage.getProductNames(), firstNameBefore);
    }

    @Step("Verify correct sorting using products names.")
    public void verifyCorrectSortInProdName(String sizeInName) {
        log.info("Verify correct sorting using products names.");
        while (true) {
            for (WebElement productName : productsPage.getProductNames()) {
                Assert.assertTrue(Pattern.compile(sizeInName).matcher(productName.getText()).find());
            }
            if (!hasNextPage()) {
                break;
            }
            String firstNameBefore = firstProductName();
            goToNextPage();
            waitForListChange(productsPage.getProductNames(), firstNameBefore);
        }
    }

    @Step("Verify correct sorting using products cards.")
    public void verifyCorrectSortInProdCard(String sizeInProdCart) {
        log.info("Verify correct sorting using products cards.");
        while (true) {
            List<String> productUrls = productsPage.getProductNames().stream()
                    .map(el -> el.getAttribute("href"))
                    .collect(Collectors.toList());
            String original = driver.getWindowHandle();
            for (String url : productUrls) {
                ((JavascriptExecutor) driver).executeScript("window.open(arguments[0])", url);
                String newTab = waiter(Duration.ofSeconds(5)).until(d -> {
                    Set<String> handles = d.getWindowHandles();
                    handles.remove(original);
                    return handles.isEmpty() ? null : handles.iterator().next();
                });
                driver.switchTo().window(newTab);
                try {
                    WebElement sizeField = productsPage.getTireRxxField();
                    waiter(Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(sizeField));
                    Assert.assertTrue(sizeField.getText().contains(sizeInProdCart));
                } finally {
                    driver.close();
                    driver.switchTo().window(original);
                }
                waitForVisibility(productsPage.getProductNames().get(0));
            }
            if (!hasNextPage()) {
                break;
            }
            String firstNameBefore = firstProductName();
            goToNextPage();
            waitForListChange(productsPage.getProductNames(), firstNameBefore);
        }
    }
}