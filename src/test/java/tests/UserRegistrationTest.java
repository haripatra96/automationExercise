package tests;


import pages.AccountInfoPage;
import pages.HomePage;
import pages.SignupLoginPage;
import utils.ConfigReader;
import utils.RandomUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserRegistrationTest extends BaseTest {

    /**
     * Scenario 2:
     * - Try signing up with an already existing email → validate error
     * - Sign up with a fresh random email
     * - Fill in account + address info
     * - Validate account created confirmation
     */
    @Test(description = "Register a new user account with valid details")
    public void testUserRegistration() {
        String newEmail = RandomUtils.generateRandomEmail();
        String address  = ConfigReader.get("Address");
        String city     = ConfigReader.get("city");
        String state    = ConfigReader.get("state");
        String zip      = ConfigReader.get("zip");
        String phone    = ConfigReader.get("phone");

        HomePage homePage = new HomePage(driver);
        homePage.navigateTo(baseUrl);

        SignupLoginPage signupLoginPage = homePage.clickSignupLogin();
        signupLoginPage.waitForPageLoad();

        // Attempt with already-registered email
        signupLoginPage.enterName("Test User");
        signupLoginPage.enterEmail("testUser@gmail.com");
        signupLoginPage.clickSignup();

        String errorMsg = signupLoginPage.getSignupErrorMessage();
        Assert.assertTrue(errorMsg.contains("Email Address already exist!"),
            "Expected duplicate email error, got: " + errorMsg);

        // Register with a fresh random email
        signupLoginPage.clearEmail();
        signupLoginPage.enterEmail(newEmail);
        signupLoginPage.clickSignup();

        AccountInfoPage accountInfoPage = signupLoginPage.waitForAccountInfoPage();
        accountInfoPage.selectTitle();
        accountInfoPage.enterPassword("TestPassword123");
        accountInfoPage.scrollToAddressSection();

        accountInfoPage.enterFirstName("Test");
        accountInfoPage.enterLastName("User");
        accountInfoPage.enterAddress(address);
        accountInfoPage.enterState(state);
        accountInfoPage.scrollToCity();
        accountInfoPage.enterCity(city);
        accountInfoPage.enterZipcode(zip);
        accountInfoPage.enterMobileNumber(phone);

        accountInfoPage.clickCreateAccount();

        String confirmationMsg = accountInfoPage.getConfirmationMessage();
        Assert.assertTrue(confirmationMsg.contains("Account Created!"),
            "Account creation failed. Got: " + confirmationMsg);

        System.out.println("Scenario 2 passed: Account created successfully for " + newEmail);
    }
}
