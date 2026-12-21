import by.emall.driver.DriverManager;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsSteps;
import by.emall.steps.RegFormSteps;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.util.ResourceBundle;

public class BaseTest {

    protected WebDriver driver;
    static ResourceBundle bundle = ResourceBundle.getBundle("test_framework");
    private final String URL = bundle.getString("path_to_url");
    protected MainPageSteps mainPageSteps;
    protected RegFormSteps regFormSteps;
    protected ProductsSteps productsSteps;

    @BeforeTest
    public void setUp() {
        driver = DriverManager.getDriver();
    }

    @BeforeClass
    public void preparationForTest() {
        driver = DriverManager.getDriver();
        mainPageSteps = new MainPageSteps(driver);
        regFormSteps = new RegFormSteps(driver);
        productsSteps = new ProductsSteps(driver);
    }

    @BeforeMethod
    public void preparation() {
        driver = DriverManager.getDriver();
        driver.get(URL);
    }

    @AfterTest
    public void tearDown() {
        DriverManager.quitDriver();
    }
}