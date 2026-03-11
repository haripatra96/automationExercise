	package pages;

	import java.time.Duration;

	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.PageFactory;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class BasePage {

	    protected WebDriver driver;
	    protected WebDriverWait wait;
	    protected JavascriptExecutor js;

	    public BasePage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        this.js = (JavascriptExecutor) driver;
	        PageFactory.initElements(driver, this);
	    }

	    protected void scrollIntoView(WebElement element) {
	        js.executeScript("arguments[0].scrollIntoView(true)", element);
	    }

	    protected String getValidationMessage(WebElement element) {
	        return (String) js.executeScript("return arguments[0].validationMessage;", element);
	    }

	    protected boolean checkValidity(WebElement element) {
	        return (Boolean) js.executeScript("return arguments[0].checkValidity();", element);
	    }
	}
