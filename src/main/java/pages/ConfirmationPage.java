package pages;

import validators.ConfirmationPageValidator;
import waits.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ConfirmationPage extends AbstractComponent {
    WebDriver driver;
    private final By confMsg = By.cssSelector(".box h1");
    private final By orderHisBtn = By.cssSelector("label[routerlink*='myorders']");
    public ConfirmationPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    public String getConfirmationMessage(){
        waitForElementToAppear(confMsg);
        WebElement confirmationMessage = driver.findElement(confMsg);
        return confirmationMessage.getText();
    }
    public ConfirmationPageValidator verifyThat(){
        return new ConfirmationPageValidator(this);
    }
    public OrderPage goToOrderPage(){
        waitForElementToAppear(orderHisBtn);
        WebElement orderHistoryButton = driver.findElement(orderHisBtn);
        orderHistoryButton.click();
        return new OrderPage(driver);
    }
}
