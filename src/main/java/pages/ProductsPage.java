package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProductsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageTitle = By.className("title");
    private final By productItems = By.className("inventory_item");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getPageTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageTitle)
        ).getText();
    }

    public int getProductCount() {
        return wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productItems)
        ).size();
    }
    private final By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");
    public void addBackpackToCart() {
        wait.until(
                ExpectedConditions.elementToBeClickable(addBackpackButton)
        ).click();

        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.className("shopping_cart_badge"),
                        "1"
                )
        );
    }
}