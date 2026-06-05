package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import validators.RegisterConfirmationValidator;
import waits.AbstractComponent;

public class RegisterConfirmationPage extends AbstractComponent {
    WebDriver driver;
    private final By successRegisterMessage = By.cssSelector(".login-wrapper h1");
    private final By loginBtn = By.cssSelector("button[routerlink='/auth']");
    public RegisterConfirmationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    public String getSuccessMessage() {
        waitForElementToAppear(loginBtn);
        return driver.findElement(successRegisterMessage).getText();
    }
    public RegisterConfirmationValidator verifyThat(){
        return new RegisterConfirmationValidator(this);
    }
}
