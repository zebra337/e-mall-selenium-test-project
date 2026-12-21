package by.emall.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//button[contains(@class, 'colour_white__FyCpn')]")
    private WebElement closeCookiesButton;
    @FindBy(xpath = "//button[contains(@class, 'KB1 banner_button')]")
    private WebElement closeHiButton;
    @FindBy(xpath = "//button[contains(@class, 'content_confirm_button')]")
    private WebElement confirmButton;
    @FindBy(xpath = "//a[contains(@href, 'login')]")
    private WebElement logInPic;
    @FindBy(xpath = "//a[contains(@href, 'cart')]")
    private WebElement cartPic;
    @FindBy(xpath = "//button[contains(@class, 'white')]")
    private WebElement registrationButton;
    @FindBy(xpath = "//button[@class='catalog_button__yhaM7']")
    private WebElement catalogButton;

    public WebElement getCloseCookiesButton() {
        return closeCookiesButton;
    }
    public WebElement getCloseHiButton() {
        return closeHiButton;
    }
    public WebElement getConfirmButton() {
        return confirmButton;
    }
    public WebElement getLogInPic() {
        return logInPic;
    }
    public WebElement getCartPic() {
        return cartPic;
    }
    public WebElement getRegistrationButton() {
        return registrationButton;
    }
    public WebElement getCatalogButton() {
        return catalogButton;
    }
}