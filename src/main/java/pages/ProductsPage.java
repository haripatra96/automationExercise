package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {

    @FindBy(id = "dismiss-button")
    private WebElement popupDismissButton;

    @FindBy(id = "search_product")
    private WebElement searchField;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = ".productinfo.text-center")
    private WebElement firstProductCard;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void dismissPopupIfPresent() {
        try {
            WebElement popup = wait.until(ExpectedConditions.visibilityOf(popupDismissButton));
            popup.click();
        } catch (Exception e) {
            System.out.println("No popup displayed");
        }
    }

    public void searchForProduct(String searchTerm) {
        wait.until(ExpectedConditions.visibilityOf(searchField)).sendKeys(searchTerm);
        searchButton.click();
    }

    public ProductDetailPage hoverAndViewFirstProduct() {
        WebElement product = wait.until(ExpectedConditions.visibilityOf(firstProductCard));
        new Actions(driver).moveToElement(product).perform();

        WebElement viewProductBtn = product.findElement(By.xpath("//a[contains(text(),'View Product')]"));
        scrollIntoView(viewProductBtn);
        viewProductBtn.click();

        return new ProductDetailPage(driver);
    }
}
