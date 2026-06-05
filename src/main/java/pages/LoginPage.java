package pages;

import validators.CheckoutPageValidator;
import validators.LoginPageValidator;
import waits.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends AbstractComponent {
    WebDriver driver;
    private final By userEmail =  By.id("userEmail");
    private final By userPassword = By.id("userPassword");
    private final By loginBtn = By.id("login");
    private final By toastError = By.cssSelector(".toast-message");
    private final By FieldError = By.cssSelector("[class*='feedback'] div");
    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public LoginPage enterEmail(String email){
        WebElement emailField = driver.findElement(userEmail);
        emailField.sendKeys(email);
        return this;
    }
    public LoginPage enterPassword(String password){
        WebElement passwordField = driver.findElement(userPassword);
        passwordField.sendKeys(password);
        return this;
    }
    public String getToastErrorMessage(){

        waitForElementToAppear(toastError);
        return driver.findElement(toastError).getText();
    }
    public String getFieldErrorMessage(){

        waitForElementToAppear(FieldError);
        return driver.findElement(FieldError).getText();
    }
    public LoginPageValidator verifyThat(){
        return new LoginPageValidator(this);
    }
    public HomePage clickLoginButton(){
        WebElement loginButton = driver.findElement(loginBtn);
        loginButton.click();
        return new HomePage(driver);
    }
    public void goToRegisterPage(){
        driver.get("https://rahulshettyacademy.com/client/#/auth/register");
    }

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
    }


}
