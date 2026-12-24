package by.emall.steps;

import by.emall.pages.CartPage;
import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import by.emall.pages.MainPage;
import org.openqa.selenium.WebDriver;

@Log4j2
public class MainPageSteps extends BaseSteps{

    final MainPage mainPage;
    final CartPage cartPage;
    final CartSteps cartSteps;

    public MainPageSteps(WebDriver driver) {
        super(driver);
        mainPage = new MainPage(driver);
        cartPage = new CartPage(driver);
        cartSteps = new CartSteps(driver);
    }

    @Step("Close all tech messages.")
    public void closeExcessPopups() {
        log.info("Click close cookies1 button.");
        clickIfPresent(mainPage.getCloseCookiesButton());
        log.info("Click close cookies2 button.");
        clickIfPresent(mainPage.getCloseCookiesButton());
        log.info("Click close Hi button.");
        clickIfPresent(mainPage.getCloseHiButton());
    }

    @Step("Close advertise-info pop-up.")
    public void closeAdvInfoPopup() {
        log.info("Click confirm adv-info button.");
        clickIfPresent(mainPage.getConfirmButton());
    }

    @Step("Click login pic.")
    public void clickLogInPic() {
        log.info("Click login pic.");
        mainPage.getLogInPic().click();
    }

    @Step("Click registration button.")
    public void clickRegistrationButton() {
        log.info("Click registration button.");
        waitForClickable(mainPage.getRegistrationButton());
        mainPage.getRegistrationButton().click();
    }

    @Step("Go to cart.")
    public void goToCartPage() {
        log.info("Go to cart.");
        mainPage.getCartPic().click();
        waitForListChange(cartPage.getProductNames(), cartSteps.firstProductName());
    }

    @Step("Open catalog.")
    public void openCatalog() {
        log.info("Open catalog.");
        mainPage.getCatalogButton().click();
    }
}