import by.emall.driver.DriverManager;
import by.emall.steps.CartSteps;
import by.emall.steps.MainPageSteps;
import by.emall.steps.ProductsSteps;
import by.emall.steps.RegFormSteps;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.util.ResourceBundle;

public class BaseTest {

    protected WebDriver driver;
    static ResourceBundle bundle = ResourceBundle.getBundle("test_framework");
    private final String URL = bundle.getString("path_to_url");
    protected MainPageSteps mainPageSteps;
    protected RegFormSteps regFormSteps;
    protected ProductsSteps productsSteps;
    protected CartSteps cartSteps;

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
        cartSteps = new CartSteps(driver);
    }

    @BeforeMethod
    public void preparation() {
        driver = DriverManager.getDriver();
        driver.get(URL);
    }

    @AfterMethod(alwaysRun = true)
    public void takeScreenshotOnFailure(ITestResult result) {
        if (!result.isSuccess()) {
            Allure.getLifecycle().addAttachment(
                    "Page screenshot", "image/png", ".png",
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
        }
    }

    @AfterTest
    public void tearDown() {
        DriverManager.quitDriver();
    }
}