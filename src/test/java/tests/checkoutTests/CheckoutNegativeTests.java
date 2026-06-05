package tests.checkoutTests;

import base.BaseTest;
import dtos.CheckoutData;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.LoginPage;

import java.io.IOException;

public class CheckoutNegativeTests extends BaseTest {
 @BeforeMethod
    public void precondition() throws IOException {
     String path = System.getProperty("user.dir") + "//src//test//java//resources//test-data//checkout-data.json";
     CheckoutData[] data = getJsonData(path,CheckoutData[].class);
     new LoginPage(getDriver())
     .enterEmail(data[0].getEmail())
     .enterPassword(data[0].getPassword())
     .clickLoginButton()
     .addProductToCart(data[0].getProduct())
     .goToCartPage()
     .verifyThat()
     .productIsDisplayed(data[0].getProduct())
     .goToCheckout();
 }
    @Test
    public void validateCheckoutWithoutAddingCountry(){

     new CheckoutPage(getDriver())
     .submitInvalidOrder()
     .verifyThat()
     .errorMessageIsCorrect();

 }
}
