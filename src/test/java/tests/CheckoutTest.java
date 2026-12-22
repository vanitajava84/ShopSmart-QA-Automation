package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCheckoutProcess() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Add product to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        // Open cart
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();

        // Checkout
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCheckout();

        // Enter customer details
        checkoutPage.enterShippingDetails(
                "John",
                "Smith",
                "411001"
        );

        // Continue to order overview
        checkoutPage.clickContinue();

        // Finish order
        checkoutPage.clickFinish();

        // Verify order confirmation
        Assert.assertEquals(
                driver.findElement(
                        org.openqa.selenium.By.className("complete-header")
                ).getText(),
                "Thank you for your order!",
                "Order confirmation message is incorrect"
        );
    }
}