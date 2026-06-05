package validators;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.RegisterPage;

import java.util.List;

public class RegisterPageValidator {
    private final RegisterPage registerPage;

    public RegisterPageValidator(RegisterPage registerPage){
        this.registerPage = registerPage;
    }

    public RegisterPage errorMessageIsCorrect(String errorMessage){
        boolean match = false;
        String error = registerPage.getFieldError();
        Assert.assertEquals(error.trim(), errorMessage.trim(), "Expected error message does not match actual.");
        return registerPage;
    }

    public RegisterPage toastErrorMessageIsCorrect(String errorMessage){
        String message = registerPage.getToastMessage();
        Assert.assertEquals(message.trim(), errorMessage.trim(), "Expected toast message does not match actual.");
        return registerPage;
    }
}
