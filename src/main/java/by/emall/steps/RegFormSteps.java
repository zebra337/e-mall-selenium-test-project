package by.emall.steps;

import io.qameta.allure.Step;
import lombok.extern.log4j.Log4j2;
import by.emall.pages.RegFormPage;
import org.openqa.selenium.*;

@Log4j2
public class RegFormSteps extends BaseSteps{

    private final RegFormPage regFormPage;

    public RegFormSteps(WebDriver driver) {
        super(driver);
        regFormPage = new RegFormPage(driver);
    }

    @Step("Enter first name.")
    public void setFirstName(String firstName) {
        log.info("Enter first name.");
        waitForVisibility(regFormPage.getFirstNameField());
        regFormPage.getFirstNameField().sendKeys(firstName);
    }

    @Step("Enter last name.")
    public void setLastName(String lastName) {
        log.info("Enter last name.");
        regFormPage.getLastNameField().sendKeys(lastName);
    }

    @Step("Enter patronymic name.")
    public void setPatronymicName(String patronymicName) {
        log.info("Enter patronymic name.");
        regFormPage.getPatronymicNameField().sendKeys(patronymicName);
    }

    @Step("Enter phone number.")
    public void setPhoneNumber(String phoneNumber) {
        log.info("Enter phone number.");
        regFormPage.getPhoneNumberField().sendKeys(phoneNumber);
    }

    @Step("Enter e-mail.")
    public void setMail(String mail) {
        log.info("Enter e-mail.");
        regFormPage.getMailField().sendKeys(mail);
    }

    @Step("Enter password.")
    public void setPassword(String password) {
        log.info("Enter password.");
        regFormPage.getPasswordField().sendKeys(password);
    }

    @Step("Enter repassword.")
    public void setRePassword(String rePassword) {
        log.info("Enter repassword.");
        regFormPage.getRePasswordField().sendKeys(rePassword);
    }

    @Step("Click user agreement check-box.")
    public void clickUserAgreementCheckBox() {
        log.info("Click user agreement check-box.");
        regFormPage.getUserAgreementCheckBox().click();
    }

    @Step("Click user data check-box.")
    public void clickUserDataCheckBox() {
        log.info("Click user data check-box.");
        regFormPage.getUserDataCheckBox().click();
    }

    @Step("Click follow-down button.")
    public void clickFollowDownButton() {
        log.info("Click follow-down button.");
        regFormPage.getFollowDownButton().click();
    }

    @Step("Click check-all check-box in consent modal.")
    public void clickCheckAllCheckBox() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", regFormPage.getCheckAllInModal());
        waitForClickable(regFormPage.getCheckAllInModal());
        regFormPage.getCheckAllInModal().click();
        log.info("Click check-all check-box.");
    }

    @Step("Click agree button.")
    public void clickAgreeButton() {
        log.info("Click agree button.");
        regFormPage.getAgreeButton().click();
    }

    @Step("Click next button.")
    public void clickNextButton() {
        log.info("Click next button.");
        regFormPage.getNextButton().click();
    }

    @Step("Get await code title.")
    public String getAwaitCodeTitle() {
        log.info("Get await code title.");
        waitForVisibility(regFormPage.getAwaitCodeTitle());
        return regFormPage.getAwaitCodeTitle().getText();
    }
}