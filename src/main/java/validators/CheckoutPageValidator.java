package validators;

import org.testng.Assert;
import pages.CheckoutPage;

public class CheckoutPageValidator {
    private final CheckoutPage checkoutPage;
    public CheckoutPageValidator(CheckoutPage checkoutPage) {
        this.checkoutPage = checkoutPage;
    }
    public CheckoutPage errorMessageIsCorrect() {
      String errorMsg = checkoutPage.getErrorMessage();
      Assert.assertEquals(errorMsg.trim(), "Please Enter Full Shipping Information", "Error message is not correct");
      return checkoutPage;
    }
}
