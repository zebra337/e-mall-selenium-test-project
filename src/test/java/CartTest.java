import by.emall.utils.AllureListener;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

@Listeners({AllureListener.class})
@Feature(value = "Cart")
public class CartTest extends BaseTest{

    @Story(value = "Products in cart")
    @Test(description = "Add products to cart")
    @Parameters({"productCount"})
    public void addProductsToCartTest(@Optional("3") int count) {
        mainPageSteps.closeExcessPopups();
        productsSteps.addProductsToCart(count);
        mainPageSteps.goToCartPage();
        cartSteps.collectCartProducts();
        cartSteps.verifyCartContains(productsSteps.getAddedProducts(), cartSteps.getCartProducts());
    }

    @Story(value = "Products in cart.")
    @Test(description = "Check total sum in cart")
    @Parameters({"productCount"})
    public void totalSumInCartTest(@Optional("3") int count) {
        mainPageSteps.closeExcessPopups();
        productsSteps.addProductsToCart(count);
        mainPageSteps.goToCartPage();
        cartSteps.collectCartProducts();
        cartSteps.calculateTotalSumInCart();
        cartSteps.verifyTotalSumInCart();
    }
}