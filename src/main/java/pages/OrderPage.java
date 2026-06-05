package pages;

import validators.OrderPageValidator;
import waits.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class OrderPage extends AbstractComponent {
    WebDriver driver;
    private final By orderName = By.xpath("//tr/td[2]");
    public OrderPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    public List <String> getProductNamesForOrders(String productName){
        waitForElementToAppear(orderName);
        List<WebElement> listOrderItems = driver.findElements(orderName);
        return listOrderItems.stream().map(WebElement::getText).collect(Collectors.toList());
        //return listOrderItems.stream().anyMatch(order -> order.getText().equalsIgnoreCase(productName));
    }
    public OrderPageValidator verifyThat(){
        return new OrderPageValidator(this);
    }
}
