package by.emall.pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

@Log4j2
public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[text()='Показать все']")
    private WebElement showAllButton;
    @FindBy(xpath = "//div[@class='pagination_label__336yO']")
    private WebElement nextPageButton;
    @FindBy(xpath = "//div[@class='dropdown_wrapper__KdCg7']//button")
    private WebElement sortButton;
    @FindBy(xpath = "//span[contains(@class, 'AOi9s')][contains(text(), 'еш')]")
    private WebElement sortByAsc;
    @FindBy(xpath = "//span[contains(@class, 'AOi9s')][contains(text(), 'ож')]")
    private WebElement sortByDesc;
    @FindBy(xpath = "//span[contains(text(),'Авто')]")
    private WebElement sectionAuto;
    @FindBy(xpath = "//span[contains(text(),'Про')]")
    private WebElement sectionProducts;
    @FindBy(xpath = "//a[text()='Шины']")
    private WebElement tiresLink;
    @FindBy(xpath = "//a[@class='content_link__4oVIE']")
    private WebElement tireRxxField;
    @FindBy(xpath = "//a[contains(text(), 'Сгу')]")
    private WebElement condensedMilkLink;
    @FindBy(xpath = "//a[@class='vertical_title__FM_Ud']")
    private List<WebElement> productNames;
    @FindBy(xpath = "//span[contains(@class, 'price_main') or contains(@class, 'price_1')]")
    private List<WebElement> productPrices;
    @FindBy(xpath = "//span[contains(@class, 'heading_count')]")
    private WebElement countOfProducts;
    @FindBy(xpath = "//div[contains(@class, 'tImgZ')]")
    private List<WebElement> addToCartButton;

    public WebElement getShowAllButton() {
        return showAllButton;
    }
    public WebElement getNextPageButton() {
        return nextPageButton;
    }
    public WebElement getSortButton() {
        return sortButton;
    }
    public WebElement getSortByAsc() {
        return sortByAsc;
    }
    public WebElement getSortByDesc() {
        return sortByDesc;
    }
    public WebElement getSectionAuto() {
        return sectionAuto;
    }
    public WebElement getSectionProducts() {
        return sectionProducts;
    }
    public WebElement getTiresLink() {
        return tiresLink;
    }
    public WebElement getTireRxxField() {
        return tireRxxField;
    }
    public WebElement getCondensedMilkLink() {
        return condensedMilkLink;
    }
    public List<WebElement> getProductNames() {
        return productNames;
    }
    public List<WebElement> getProductPrices() {
        return productPrices;
    }
    public WebElement getCountOfProducts() {
        return countOfProducts;
    }
    public List<WebElement> getAddToCartButton() {
        return addToCartButton;
    }
}