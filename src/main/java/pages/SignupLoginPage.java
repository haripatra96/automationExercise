package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignupLoginPage extends BasePage {

    @FindBy(xpath = "//h2[text()='New User Signup!']")
    private WebElement signupHeading;

    @FindBy(xpath = "//input[@data-qa='signup-name']")
    private WebElement signupNameField;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement signupEmailField;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(css = ".signup-form p")
    private WebElement signupErrorMessage;

    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOf(signupHeading));
    }

    public void enterName(String name) {
        signupNameField.sendKeys(name);
    }

    public void enterEmail(String email) {
        signupEmailField.sendKeys(email);
    }

    public void clearEmail() {
        signupEmailField.clear();
    }

    public void clickSignup() {
        signupButton.click();
    }

    public String getSignupErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(signupErrorMessage)).getText();
    }

    public String getEmailValidationMessage() {
        return getValidationMessage(signupEmailField);
    }

    public AccountInfoPage waitForAccountInfoPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            org.openqa.selenium.By.xpath("//h2[contains(.,'Enter Account Information')]")
        ));
        return new AccountInfoPage(driver);
    }
}
