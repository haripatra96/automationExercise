package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailPage extends BasePage {

    @FindBy(css = ".product-information h2")
    private WebElement productName;

    @FindBy(id = "quantity")
    private WebElement quantityField;

    @FindBy(css = ".btn.btn-default.cart")
    private WebElement addToCartButton;

    @FindBy(css = ".modal-content")
    private WebElement confirmationModal;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOf(productName)).getText();
    }

    public String getQuantity() {
        return quantityField.getAttribute("value");
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public CartPage clickViewCartInConfirmation() {
        WebElement modal = wait.until(ExpectedConditions.visibilityOf(confirmationModal));
        WebElement viewCartBtn = modal.findElement(By.xpath("//a[contains(.,'View Cart')]"));
        viewCartBtn.click();
        return new CartPage(driver);
    }
}
