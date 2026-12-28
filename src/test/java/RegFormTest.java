import by.emall.models.TestData;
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

    @Story(value = "Filling of the registration form")
    @Test(description = "Positive filling of registration form", dataProvider = "regData", dataProviderClass = JsonReader.class)
    public void checkRegFormData(TestData testData) {
        mainPageSteps.closeExcessPopups();
        mainPageSteps.closeAdvInfoPopup();
        mainPageSteps.clickLogInPic();
        mainPageSteps.clickRegistrationButton();
        regFormSteps.setFirstName(testData.getRegData().getFirstName());
        regFormSteps.setLastName(testData.getRegData().getLastName());
        regFormSteps.setPatronymicName(testData.getRegData().getPatronymicName());
        regFormSteps.setPhoneNumber(testData.getRegData().getPhoneNumber());
        regFormSteps.setMail(testData.getRegData().getMail());
        regFormSteps.setPassword(testData.getRegData().getPassword());
        regFormSteps.setRePassword(testData.getRegData().getRePassword());
        regFormSteps.clickUserAgreementCheckBox();
        regFormSteps.clickUserDataCheckBox();
        regFormSteps.clickFollowDownButton();
        regFormSteps.clickCheckAllCheckBox();
        regFormSteps.clickAgreeButton();
        regFormSteps.clickNextButton();
        Assert.assertTrue(regFormSteps.getAwaitCodeTitle().contains(testData.getRegData().getWrapperTitle()));
    }
}