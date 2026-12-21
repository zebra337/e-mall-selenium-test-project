import by.emall.utils.AllureListener;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({AllureListener.class})
@Feature(value = "Registration form")
public class ProductSortTest extends BaseTest {

    @Story(value = "Sorting by filter button")
    @Test(description = "Sorting condensed milk by price in ascending order")
    public void sortByPriceAsc() {
        mainPageSteps.closeExcessPopups();
        mainPageSteps.openCatalog();
        productsSteps.hoverCatGroceryProducts();
        productsSteps.goToPosCondensedMilk();
        mainPageSteps.closeAdvInfoPopup();
        productsSteps.clickSortButton();
        productsSteps.chooseAscPrice();
        productsSteps.verifySortByPriceAsc();
    }

    @Story(value = "Sorting by filter button")
    @Test(description = "Sorting condensed milk by price in descending order")
    public void sortByPriceDesc() {
        mainPageSteps.closeExcessPopups();
        mainPageSteps.openCatalog();
        productsSteps.hoverCatGroceryProducts();
        productsSteps.goToPosCondensedMilk();
        mainPageSteps.closeAdvInfoPopup();
        productsSteps.clickSortButton();
        productsSteps.chooseDescPrice();
        productsSteps.verifySortByPriceDesc();
    }
}