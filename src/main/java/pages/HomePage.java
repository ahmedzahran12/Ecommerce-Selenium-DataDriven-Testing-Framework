package pages;

import validators.HomePageValidator;
import waits.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage extends AbstractComponent {
    WebDriver driver;
    private final By product = By.cssSelector(".mb-3");
    private final By toast = By.cssSelector("#toast-container");
    private final By spinner = By.cssSelector(".ng-animating");
    private final By cartBtn = By.cssSelector("[routerlink*='cart']");
    private final By addCartBtn = By.cssSelector(".w-10");
    public HomePage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    public WebElement getProductByName(String productName){
        waitForElementToAppear(product);
        List<WebElement> products = driver.findElements(product);
        return products.stream().filter(product->product.findElement(By.tagName("b")).getText().equals(productName)).findFirst().orElse(null);
    }
    public String getCurrentUrl(){
        waitForUrlToContain("dash");
        return driver.getCurrentUrl();
    }
    public HomePageValidator verifyThat(){
        return new HomePageValidator(this);
    }
    public HomePage addProductToCart(String productName){
        waitForElementToDisappear(toast);
        getProductByName(productName).findElement(addCartBtn).click();
        waitForElementToAppear(toast);
        waitForElementToDisappear(spinner);
        return this;
    }
    public CartPage goToCartPage(){
        WebElement cartButton = driver.findElement(cartBtn);
        cartButton.click();
        return new CartPage(driver);
     }
}
