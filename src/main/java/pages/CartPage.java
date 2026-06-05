package pages;

import validators.CartPageValidator;
import waits.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends AbstractComponent {
    WebDriver driver;
    private final By productCard = By.cssSelector(".cartSection h3");
    private final By checkOutBtn = By.cssSelector(".totalRow button");
    public CartPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    public List<String> getDisplayedProductsNames(){
        waitForElementToAppear(productCard);
        List<WebElement> cartItems = driver.findElements(productCard);
        return cartItems.stream().map(WebElement::getText).collect(Collectors.toList());
         //cartItems.stream().anyMatch(item -> item.getText().equalsIgnoreCase(productName));
    }
    public CartPageValidator verifyThat(){
        return new CartPageValidator(this);
    }
    public CheckoutPage goToCheckout(){
        WebElement checkoutButton = driver.findElement(checkOutBtn);
        checkoutButton.click();
        return new CheckoutPage(driver);
    }
}
