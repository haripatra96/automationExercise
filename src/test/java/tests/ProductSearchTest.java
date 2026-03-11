package tests;

import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailPage;
import pages.ProductsPage;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductSearchTest extends BaseTest {

    /**
     * Scenario 1:
     * - Navigate to site, go to Products page
     * - Handle popup if present
     * - Search for "Blue Top"
     * - Hover over first result and click View Product
     * - Add to cart and validate cart contents
     */
    @Test(description = "Search for a product, add to cart and validate cart")
    public void testProductSearchAndAddToCart() {
        String searchItem = ConfigReader.get("SearchItem");

        HomePage homePage = new HomePage(driver);
        homePage.navigateTo(baseUrl);

        ProductsPage productsPage = homePage.clickProducts();
        productsPage.dismissPopupIfPresent();
        productsPage.searchForProduct(searchItem);

        ProductDetailPage productDetailPage = productsPage.hoverAndViewFirstProduct();
        String expectedProductName = productDetailPage.getProductName();
        String expectedQuantity = productDetailPage.getQuantity();

        productDetailPage.clickAddToCart();

        CartPage cartPage = productDetailPage.clickViewCartInConfirmation();

        String actualProductName = cartPage.getCartProductName();
        String actualQuantity = cartPage.getCartQuantity();

        Assert.assertEquals(actualProductName, expectedProductName, "Product name mismatch in cart");
        Assert.assertEquals(actualQuantity, expectedQuantity, "Product quantity mismatch in cart");

        System.out.println("Scenario 1 passed: Product added to cart successfully.");
    }
}
