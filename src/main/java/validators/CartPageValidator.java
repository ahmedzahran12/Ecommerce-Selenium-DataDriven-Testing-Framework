package validators;

import org.testng.Assert;
import pages.CartPage;

import java.util.List;

public class CartPageValidator {

    private final CartPage cartPage;

    public CartPageValidator(CartPage cartPage) {
        this.cartPage = cartPage;
    }

    public CartPage productIsDisplayed(String productName){
        List<String > actualProductNames = cartPage.getDisplayedProductsNames();
        boolean isFound = actualProductNames.stream().anyMatch(name -> name.equalsIgnoreCase(productName));
        Assert.assertTrue(isFound, "Expected product" + productName + "is not found in cart!");
        return cartPage;
    }

}
