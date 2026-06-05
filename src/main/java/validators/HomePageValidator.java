package validators;

import pages.HomePage;

public class HomePageValidator {
    private HomePage homePage;

    public HomePageValidator(HomePage homePage) {
        this.homePage = homePage;
    }

    public HomePage redirectionIsSuccessful(){
        String currentUrl = homePage.getCurrentUrl();
        String expectedUrl = "https://rahulshettyacademy.com/client/#/dashboard/dash";
        assert currentUrl.equals(expectedUrl) : "Redirection failed. Expected URL: " + expectedUrl + ", but got: " + currentUrl;
        return homePage;
    }

}
