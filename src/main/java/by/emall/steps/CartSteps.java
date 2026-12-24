package by.emall.steps;

import by.emall.pages.CartPage;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import java.util.LinkedHashMap;
import java.util.Map;

@Log4j2
public class CartSteps extends BaseSteps{

    private final CartPage cartPage;

    public CartSteps(WebDriver driver) {
        super(driver);
        cartPage = new CartPage(driver);
    }

    Double totalSumInCart = 0.0;
    private final Map<String, String> cartProducts = new LinkedHashMap<>();

    public String firstProductName() {
        return cartPage.getProductNames().isEmpty()
                ? ""
                : cartPage.getProductNames().get(0).getText().trim();
    }

    public Map<String, String> getCartProducts() {
        return cartProducts;
    }

    @Step("Collect products to Map<String name, String price> addedProducts from cart page.")
    public void collectCartProducts() {
        log.info("Collect cart products.");
        cartProducts.clear();
        for (int i = 0; i < cartPage.getProductNames().size(); i++) {
            String name = cartPage.getProductNames().get(i).getText();
            String price = cartPage.getProductPrices().get(i).getText();
            cartProducts.put(name, price);
        }
    }

    @Step("Verify matching of choose products from product page with products in cart.")
    public void verifyCartContains(Map<String, String> expectedProducts, Map<String, String> cartProducts) {
        Assert.assertEquals(expectedProducts, cartProducts);
    }

    @Step("Calculate total sum (Double) in cart.")
    public void calculateTotalSumInCart() {
        log.info("Calculate total sum in cart.");
        for (String priceText : cartProducts.values()) {
            String clearPriceText = priceText.split("\n")[0].trim();
            totalSumInCart += parsePrice(clearPriceText);
        }
    }

    @Step("Verify matching of calculated sum in cart and total sum in cart.")
    public void verifyTotalSumInCart() {
        log.info("Verify total sum in cart.");
        double totalSumValue = parsePrice(getOwnText(cartPage.getTotalPriceField()));
        Assert.assertEquals(totalSumValue, totalSumInCart);
    }
}