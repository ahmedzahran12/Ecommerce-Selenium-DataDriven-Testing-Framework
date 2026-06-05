package validators;

import org.testng.Assert;
import pages.OrderPage;

import java.util.List;

public class OrderPageValidator {
    private final OrderPage orderPage;
    public OrderPageValidator(OrderPage orderPage) {
        this.orderPage = orderPage;
    }

    public OrderPage orderIsDisplayed(String productName){
        List<String> orderNames = orderPage.getProductNamesForOrders(productName);
        boolean isFound = orderNames.stream().anyMatch(name -> name.equalsIgnoreCase(productName));
        Assert.assertTrue(isFound, "Expected product name '" + productName + "' was not found in the order list.");
        return orderPage;
    }
}
