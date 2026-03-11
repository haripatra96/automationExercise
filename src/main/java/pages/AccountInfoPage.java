package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountInfoPage extends BasePage {

    @FindBy(css = "#uniform-id_gender1")
    private WebElement titleRadioButton;

    @FindBy(css = "#password")
    private WebElement passwordField;

    @FindBy(xpath = "//h2[contains(.,'Address Information')]")
    private WebElement addressInfoHeading;

    @FindBy(id = "first_name")
    private WebElement firstNameField;

    @FindBy(id = "last_name")
    private WebElement lastNameField;

    @FindBy(id = "address1")
    private WebElement addressField;

    @FindBy(id = "state")
    private WebElement stateField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "zipcode")
    private WebElement zipcodeField;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberField;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(css = "#form div h2 b")
    private WebElement confirmationMessage;

    public AccountInfoPage(WebDriver driver) {
        super(driver);
    }

    public void selectTitle() {
        titleRadioButton.click();
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void scrollToAddressSection() {
        scrollIntoView(addressInfoHeading);
    }

    public void enterFirstName(String firstName) {
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameField.sendKeys(lastName);
    }

    public void enterAddress(String address) {
        addressField.sendKeys(address);
    }

    public void enterState(String state) {
        stateField.sendKeys(state);
    }

    public void scrollToCity() {
        scrollIntoView(cityField);
    }

    public void enterCity(String city) {
        cityField.sendKeys(city);
    }

    public void enterZipcode(String zipcode) {
        zipcodeField.sendKeys(zipcode);
    }

    public void enterMobileNumber(String mobileNumber) {
        mobileNumberField.sendKeys(mobileNumber);
    }

    public void clickCreateAccount() {
        createAccountButton.click();
    }

    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOf(confirmationMessage)).getText();
    }

    public String getAddressValidationMessage() {
        return getValidationMessage(addressField);
    }

    public boolean isCityValid() {
        return checkValidity(cityField);
    }
}

