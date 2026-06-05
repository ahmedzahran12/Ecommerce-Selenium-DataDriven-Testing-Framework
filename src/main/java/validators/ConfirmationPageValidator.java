package validators;

import org.testng.Assert;
import pages.ConfirmationPage;

public class ConfirmationPageValidator {
    private final ConfirmationPage confirmationPage;

    public ConfirmationPageValidator(ConfirmationPage confirmationPage) {
        this.confirmationPage = confirmationPage;
    }
    public ConfirmationPage confMsgIsCorrect(){
        String confMsg = confirmationPage.getConfirmationMessage();
        Assert.assertEquals(confMsg, "THANKYOU FOR THE ORDER.", "Confirmation message does not match expected value.");
        return confirmationPage;
    }
}
