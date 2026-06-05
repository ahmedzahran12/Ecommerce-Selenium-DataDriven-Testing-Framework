package tests.loginTests;

import base.BaseTest;
import dtos.LoginData;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import java.io.IOException;

public class LoginTest extends BaseTest {
@Test(dataProvider = "getLoginData")
    public void testLoginScenarios(LoginData data){
    System.out.println("Executing Scenario " + data.getScenario());
    new LoginPage(getDriver())
    .enterEmail(data.getEmail())
    .enterPassword(data.getPassword())
    .clickLoginButton();
    if(data.getIsValidUser()){
        new HomePage(getDriver())
        .verifyThat()
        .redirectionIsSuccessful();
    }
    else if(data.getErrorType().equalsIgnoreCase("toast")) {
        new LoginPage(getDriver())
        .verifyThat()
        .toastErrorMessageIsCorrect(data.getExpectedMessage());
    }
    else {
        new LoginPage(getDriver())
        .verifyThat()
        .fieldErrorMessageIsCorrect(data.getExpectedMessage());
    }

}
@DataProvider(parallel = true)
    public Object[][] getLoginData() throws IOException {
    String path = System.getProperty("user.dir") + "//src//test//java//resources//test-data//login-data.json";
    LoginData[] loginData = getJsonData(path,LoginData[].class);
    Object[][] loginDataProvider = new Object[loginData.length][1];
    for (int i = 0; i < loginData.length; i++) {
        loginDataProvider[i][0] = loginData[i];
    }
    return loginDataProvider;
}
}
