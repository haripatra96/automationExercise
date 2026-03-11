package tests;

import utils.ConfigReader;
import utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        baseUrl = ConfigReader.get("url");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}

