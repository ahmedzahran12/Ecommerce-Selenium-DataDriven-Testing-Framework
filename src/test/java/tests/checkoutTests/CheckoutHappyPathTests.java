package tests.checkoutTests;

import base.BaseTest;

import dtos.CheckoutData;
import org.testng.annotations.*;
import pages.*;
import retry.RetryAnalyzer;


import java.io.IOException;

public class CheckoutHappyPathTests extends BaseTest {


    @BeforeMethod
    public void preCondition(Object[] testArgs) {
        CheckoutData data = (CheckoutData) testArgs[0];
         new LoginPage(getDriver())
         .enterEmail(data.getEmail())
         .enterPassword(data.getPassword())
         .clickLoginButton()
         .addProductToCart(data.getProduct())
         .goToCartPage()
         .verifyThat()
         .productIsDisplayed(data.getProduct())
         .goToCheckout();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class, dataProvider = "getData")
    public void verifyOrderIsPlacedSuccessfully(CheckoutData data) {
        new CheckoutPage(getDriver())
        .enterCountry(data.getCountry())
        .submitValidOrder()
        .verifyThat()
        .confMsgIsCorrect()
        .goToOrderPage()
        .verifyThat()
        .orderIsDisplayed(data.getProduct());
    }
    @DataProvider(parallel = true)
    public static Object[][] getData() throws IOException {
        String path = System.getProperty("user.dir") + "//src//test//java//resources//test-data//checkout-data.json";
        CheckoutData[] data = getJsonData(path,CheckoutData[].class);
        Object[][] dataProviderArray = new Object[data.length][1];
        for (int i = 0; i < data.length; i++) {
            dataProviderArray[i][0] = data[i];
        }
        return dataProviderArray;

    }
}
