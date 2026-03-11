package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    @FindBy(css = ".cart_info")
    private WebElement cartTable;

    @FindBy(css = ".cart_description h4 a")
    private WebElement cartProductName;

    @FindBy(css = ".cart_quantity button")
    private WebElement cartQuantity;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getCartProductName() {
        wait.until(ExpectedConditions.visibilityOf(cartTable));
        return cartProductName.getText();
    }

    public String getCartQuantity() {
        return cartQuantity.getText();
    }
}

