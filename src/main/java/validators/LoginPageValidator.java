package validators;

import org.testng.Assert;
import pages.LoginPage;

public class LoginPageValidator {

    private final LoginPage loginPage;
    public LoginPageValidator(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    public LoginPage toastErrorMessageIsCorrect(String error){
        String errorMessage = loginPage.getToastErrorMessage();
        Assert.assertEquals(errorMessage.trim(), error,"Error message is incorrect");
        return loginPage;
    }
    public LoginPage fieldErrorMessageIsCorrect(String error){
        String errorMessage = loginPage.getFieldErrorMessage();
        Assert.assertEquals(errorMessage.trim(), error,"Error message is incorrect");
        return loginPage;
    }
}
