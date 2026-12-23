package by.emall.steps;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public abstract class BaseSteps{

    protected final WebDriver driver;

    protected BaseSteps(WebDriver driver) {
        this.driver = driver;
    }

    protected String getOwnText(WebElement element) {
        return (String) ((JavascriptExecutor) driver).executeScript(
                "return Array.from(arguments[0].childNodes)" +
                        "    .filter(n => n.nodeType === 3)" +
                        "    .map(n => n.textContent)" +
                        "    .join('').trim();",
                element);
    }

    public Double parsePrice(String priceText) {
        return Double.parseDouble(
                priceText.replaceAll("[\\s\\p{Z}]+", "")
                        .replace(',', '.')
                        .replaceAll("[^0-9.]", "")
        );
    }

    protected WebDriverWait waiter(Duration timeout) {
        return new WebDriverWait(driver, timeout);
    }

    protected void waitForVisibility(WebElement element) {
        waiter(Duration.ofSeconds(1))
                .until(ExpectedConditions.visibilityOf(element));
    }

    protected void waitForClickable(WebElement element) {
        waiter(Duration.ofSeconds(1))
                .until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void clickIfPresent(WebElement element) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(1))
                    .until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (NoSuchElementException | TimeoutException e) {
        }
    }

    protected void waitForListChange(List<WebElement> items, String previousFirstText) {
        new WebDriverWait(driver, Duration.ofSeconds(1)).until(d -> {
            List<WebElement> fresh = items;
            return !fresh.isEmpty()
                    && !fresh.get(0).getText().trim().equals(previousFirstText);
        });
    }
}