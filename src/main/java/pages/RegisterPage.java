package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import validators.RegisterPageValidator;
import waits.AbstractComponent;

import java.util.List;

public class RegisterPage extends AbstractComponent {
    WebDriver driver;
    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By email = By.id("userEmail");
    private final By phoneNumber = By.id("userMobile");
    private final By occupation = By.cssSelector(".custom-select");
    private final By gender = By.cssSelector("input[type='radio']");
    private final By password = By.id("userPassword");
    private final By confirmPassword = By.id("confirmPassword");
    private final By ageCheck = By.cssSelector("input[type='checkbox']");
    private final By registerBtn = By.id("login");
    private final By fieldError  = By.cssSelector(".invalid-feedback div");
    private final By toastMessage = By.cssSelector(".toast-message");

    public RegisterPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }
    public RegisterPage enterFirstName(String name){
        driver.findElement(firstName).sendKeys(name);
        return this;
    }
    public RegisterPage enterLastName(String name){
        driver.findElement(lastName).sendKeys(name);
        return this;
    }
    public RegisterPage enterEmail(String userEmail){
         driver.findElement(email).sendKeys(userEmail);
         return this;
    }
    public RegisterPage enterPhone(String phone){
        driver.findElement(phoneNumber).sendKeys(phone);
        return this;
    }
    public RegisterPage enterOccupation(String occupation){
        Select dropDown = new Select(driver.findElement(this.occupation));
        dropDown.selectByVisibleText(occupation);
        return this;
    }
    public RegisterPage selectGender(String gender){
        List<WebElement> genders = driver.findElements(this.gender);
        if(gender.equals("Male")){
            genders.stream().filter(g->g.getAttribute("value").equals("Male")).findFirst().get().click();
        }
        else{
            genders.stream().filter(g->g.getAttribute("value").equals("Female")).findFirst().get().click();
        }
        return this;
    }
    public RegisterPage enterPassword(String password){
        driver.findElement(this.password).sendKeys(password);
        return this;
    }
    public RegisterPage enterConfirmPassword(String confirmPassword){
        driver.findElement(this.confirmPassword).sendKeys(confirmPassword);
        return this;
    }
    public RegisterPage tickAgeBox(){
        driver.findElement(this.ageCheck).click();
        return this;
    }
    public RegisterConfirmationPage clickRegisterButton(){
        driver.findElement(this.registerBtn).click();
        return new RegisterConfirmationPage(driver);
    }
    public String getFieldError(){
        waitForElementToAppear(fieldError);
        return driver.findElement(this.fieldError).getText();
    }
    public String getToastMessage(){
        waitForElementToAppear(toastMessage);
        return driver.findElement(toastMessage).getText();
    }
    public RegisterPageValidator verifyThat(){
        return new RegisterPageValidator(this);
    }


}
