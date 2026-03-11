package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[contains(@href,'products') and contains(text(),'Products')]")
    private WebElement productsLink;

    @FindBy(xpath = "//a[@href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = ".pull-left")
    private WebElement pageLoadIndicator;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String url) {
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOf(pageLoadIndicator));
    }

    public ProductsPage clickProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(productsLink)).click();
        return new ProductsPage(driver);
    }

    public SignupLoginPage clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginLink)).click();
        return new SignupLoginPage(driver);
    }
}
