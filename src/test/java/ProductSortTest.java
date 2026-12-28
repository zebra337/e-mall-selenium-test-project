import by.emall.models.TestData;
import by.emall.utils.AllureListener;
import by.emall.utils.JsonReader;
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

    @Story(value = "Sorting by products parameters")
    @Test(description = "Sorting summer tires by size (R18/R20/R22) using names of products", dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingName(TestData testData) {
        mainPageSteps.closeExcessPopups();
        mainPageSteps.openCatalog();
        productsSteps.hoverCatAutoProducts();
        productsSteps.goToPosAllTires();
        productsSteps.showAllSortingPosition();
        productsSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsSteps.verifyCorrectSortInProdName(testData.getSizeOfTireData().getSizeInName());
    }

    @Story(value = "Sorting by products parameters")
    @Test(description = "Sorting summer tires by size (R18/R20/R22) using cards of products", dataProvider = "sizeOfTireData", dataProviderClass = JsonReader.class)
    public void sortBySizeOfTiresUsingProdCard(TestData testData) {
        mainPageSteps.closeExcessPopups();
        mainPageSteps.openCatalog();
        productsSteps.hoverCatAutoProducts();
        productsSteps.goToPosAllTires();
        productsSteps.showAllSortingPosition();
        productsSteps.chooseSizeOfTire(testData.getSizeOfTireData().getSizeXPath());
        productsSteps.verifyCorrectSortInProdCard(testData.getSizeOfTireData().getSizeInProdCart());
    }
}