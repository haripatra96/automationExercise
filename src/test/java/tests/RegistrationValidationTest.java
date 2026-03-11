package tests;

import pages.AccountInfoPage;
import pages.HomePage;
import pages.SignupLoginPage;
import utils.RandomUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationValidationTest extends BaseTest {

    /**
     * Scenario 3:
     * - Attempt signup with invalid email format → validate browser warning
     * - Retry with a valid email
     * - Fill partial account info (skip mandatory fields)
     * - Validate missing mandatory field warnings
     */
    @Test(description = "Validate email format and mandatory field warnings during registration")
    public void testRegistrationValidations() {
        String newEmail = RandomUtils.generateRandomEmail();

        HomePage homePage = new HomePage(driver);
        homePage.navigateTo(baseUrl);

        SignupLoginPage signupLoginPage = homePage.clickSignupLogin();
        signupLoginPage.waitForPageLoad();

        // Enter invalid email (no @ symbol)
        signupLoginPage.enterName("Test User");
        signupLoginPage.enterEmail("testUssdfdfsg12er");
        signupLoginPage.clickSignup();

        String emailValidationMsg = signupLoginPage.getEmailValidationMessage();
        try {
            Assert.assertTrue(emailValidationMsg.contains("Please include an '@' in the email address."),
                "Unexpected validation message: " + emailValidationMsg);
            System.out.println("Email format validation message shown: " + emailValidationMsg);
        } catch (Exception e) {
            System.out.println("Email validation message not shown as expected.");
        }

        // Register with valid email, fill only partial form
        signupLoginPage.clearEmail();
        signupLoginPage.enterEmail(newEmail);
        signupLoginPage.clickSignup();

        AccountInfoPage accountInfoPage = signupLoginPage.waitForAccountInfoPage();
        accountInfoPage.selectTitle();
        accountInfoPage.enterPassword("TestPassword123");
        accountInfoPage.scrollToAddressSection();

        accountInfoPage.enterFirstName("Test");
        accountInfoPage.enterLastName("User");
        // Intentionally skip address, state, city, zip, mobile → trigger mandatory field warnings

        accountInfoPage.scrollToCity();
        accountInfoPage.clickCreateAccount();

        // Validate address field is invalid (mandatory)
        String addressValidationMsg = accountInfoPage.getAddressValidationMessage();
        boolean cityIsValid = accountInfoPage.isCityValid();

        try {
            Assert.assertFalse(cityIsValid, "City field should be invalid when empty");
            Assert.assertTrue(addressValidationMsg.contains("Please fill out this field"),
                "Expected mandatory field message, got: " + addressValidationMsg);
            System.out.println("Mandatory field validation passed.");
        } catch (Exception e) {
            System.out.println("Mandatory field validation message not triggered as expected.");
        }
    }
}

