package tests.registerTests;
import base.BaseTest;
import dtos.RegisterData;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.RegisterConfirmationPage;
import pages.RegisterPage;

import java.io.IOException;

public class RegisterTest extends BaseTest {
    @Test(dataProvider = "getRegisterData")
    public void testRegisterScenarios(RegisterData data) {
        System.out.println("Executing Scenario " + data.getScenario());
        String emailToUse = data.getEmail();
        new LoginPage(getDriver())
        .goToRegisterPage();

        if (data.getIsValidRegistration()) {

            String timestamp = String.valueOf(System.currentTimeMillis());
            emailToUse = emailToUse.replace("@", "_" + timestamp + "@");

        }
        new RegisterPage(getDriver())
        .enterFirstName(data.getFirstName())
        .enterLastName(data.getLastName())
        .enterEmail(emailToUse)
        .enterPhone(data.getPhoneNumber())
        .enterOccupation(data.getOccupation())
        .selectGender(data.getGender())
        .enterPassword(data.getPassword())
        .enterConfirmPassword(data.getConfirmPassword())
        .tickAgeBox()
        .clickRegisterButton();

        if(data.getIsValidRegistration()) {
            new RegisterConfirmationPage(getDriver())
            .verifyThat()
            .confirmationMessageIsCorrect(data.getExpectedMessage());
        }
        else if (data.getErrorType().equalsIgnoreCase("toast")) {
            new RegisterPage(getDriver())
            .verifyThat()
            .toastErrorMessageIsCorrect(data.getExpectedMessage());
        }
        else{
            new RegisterPage(getDriver())
            .verifyThat()
            .errorMessageIsCorrect(data.getExpectedMessage());
            }

        }

    @DataProvider(parallel = true)
    public Object[][] getRegisterData() throws IOException {
        String path = System.getProperty("user.dir") + "//src//test//java//resources//test-data//register-data.json";
        RegisterData[] registerData = getJsonData(path,RegisterData[].class);
        Object[][] registerDataProvider = new Object[registerData.length][1];
        for (int i = 0; i < registerData.length; i++) {
            registerDataProvider[i][0] = registerData[i];
        }
        return registerDataProvider;
    }

}
