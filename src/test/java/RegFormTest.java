import by.emall.models.UserData;
import by.emall.utils.AllureListener;
import by.emall.utils.JsonReader;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({AllureListener.class})
@Feature(value = "Registration form")
public class RegFormTest extends BaseTest {

    @Test(description = "Check registration form data.", dataProvider = "userData", dataProviderClass = JsonReader.class)
    @Story(value = "Filling of the registration form")
    public void checkRegFormData(UserData userData) {
        mainPageSteps.closeExcessPopups();
        mainPageSteps.closeAdvInfoPopup();
        mainPageSteps.clickLogInPic();
        mainPageSteps.clickRegistrationButton();
        regFormSteps.setFirstName(userData.getFirstName());
        regFormSteps.setLastName(userData.getLastName());
        regFormSteps.setPatronymicName(userData.getPatronymicName());
        regFormSteps.setPhoneNumber(userData.getPhoneNumber());
        regFormSteps.setMail(userData.getMail());
        regFormSteps.setPassword(userData.getPassword());
        regFormSteps.setRePassword(userData.getRePassword());
        regFormSteps.clickUserAgreementCheckBox();
        regFormSteps.clickUserDataCheckBox();
        regFormSteps.clickFollowDownButton();
        regFormSteps.clickCheckAllCheckBox();
        regFormSteps.clickAgreeButton();
        regFormSteps.clickNextButton();
        Assert.assertTrue(regFormSteps.getAwaitCodeTitle().contains(userData.getAwaitCodeTitle()));
    }
}