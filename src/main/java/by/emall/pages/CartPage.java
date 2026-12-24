package by.emall.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

@Log4j2
public class CartPage extends BasePage{

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[@class='cart_prices__total__Gtyvn']//span[2]")
    private WebElement totalPriceField;
    @FindBy(xpath = "//div[contains(@class, 'dlqac')]//a[@class='product_name__4NbXl']")
    private List<WebElement> productNames;
    @FindBy(xpath = "//div[contains(@class, 'dlqac')]//span[contains(@class, 'ZI_hw')]")
    private List<WebElement> productPrices;

    public WebElement getTotalPriceField() {
        return totalPriceField;
    }
    public List<WebElement> getProductNames() {
        return productNames;
    }
    public List<WebElement> getProductPrices() {
        return productPrices;
    }
}