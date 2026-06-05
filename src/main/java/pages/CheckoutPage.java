package pages;

import validators.CheckoutPageValidator;
import waits.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutPage extends AbstractComponent {
    WebDriver driver;
    private final By countrySelection = By.cssSelector("input[placeholder='Select Country']");
    private final By countryDropdown = By.cssSelector("section[class*='ta'] button span");
    private final By placeHolderBtn = By.cssSelector(".actions a");
    private final By errorMessage = By.cssSelector(".toast-title");

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public CheckoutPage enterCountry(String country) {
        WebElement selectCountry = driver.findElement(countrySelection);
        selectCountry.sendKeys(country);
        waitForElementToAppear(countryDropdown);
        List<WebElement> countryOptions = driver.findElements(countryDropdown);
        WebElement countryOption = countryOptions.stream().filter(option -> option.getText().equalsIgnoreCase(country))
                .findFirst().orElseThrow(() -> new RuntimeException("Country not found: " + country));
        countryOption.click();
        return this;
    }
    public String getErrorMessage() {
        waitForElementToAppear(errorMessage);
        return driver.findElement(errorMessage).getText();
    }
    public CheckoutPageValidator verifyThat(){
        return new CheckoutPageValidator(this);
    }

    public ConfirmationPage submitValidOrder() {
        WebElement placeOrderButton = driver.findElement(placeHolderBtn);
        placeOrderButton.click();
        return new ConfirmationPage(driver);
    }

    public CheckoutPage submitInvalidOrder() {
        waitForElementToAppear(placeHolderBtn);
        WebElement placeOrderButton = driver.findElement(placeHolderBtn);
        placeOrderButton.click();
        return this;
    }

}
