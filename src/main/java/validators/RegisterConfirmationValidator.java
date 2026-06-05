package validators;

import org.testng.Assert;
import pages.RegisterConfirmationPage;

public class RegisterConfirmationValidator {
    private final RegisterConfirmationPage registerConfirmationPage;

    public RegisterConfirmationValidator(RegisterConfirmationPage registerConfirmationPage) {
        this.registerConfirmationPage = registerConfirmationPage;
    }

    public RegisterConfirmationPage confirmationMessageIsCorrect(String message){
        String confMessage = registerConfirmationPage.getSuccessMessage();
        Assert.assertEquals(confMessage, message, "Expected success message does not match actual.");
        return registerConfirmationPage;
    }
}
