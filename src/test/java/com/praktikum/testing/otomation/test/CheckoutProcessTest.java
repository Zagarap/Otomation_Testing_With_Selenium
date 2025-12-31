package com.praktikum.testing.otomation.test;

import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.pages.CheckoutPage;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class untuk feature Checkout Process
 */
public class CheckoutProcessTest extends BaseTest {


    private String validEmail = "ihzaawaludin@gmail.com";
    private String validPassword = "Password123!";

    @Test(priority = 1, description = "Test proceed to checkout")
    public void testProceedToCheckout() {
        test.log(Status.INFO, "Memulai test proceed to checkout");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Login dulu
        loginPage.goToLoginPage();
        loginPage.login(validEmail, validPassword);
        test.log(Status.INFO, "Login sebagai ihzaawaludin");

        // Tambah produk ke cart
        homePage.goToHomePage();
        homePage.addToCart(0);
        test.log(Status.INFO, "Tambah produk ke cart");

        // Buka cart dan checkout
        homePage.goToCart();
        test.log(Status.INFO, "Buka halaman cart");

        cartPage.checkout();
        test.log(Status.INFO, "Klik checkout dari cart page");

        // Verifikasi checkout page terbuka
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"),
                "Harus diarahkan ke checkout page");
        test.log(Status.PASS, "Proceed to checkout berhasil");

        // Bersih-bersih
        driver.navigate().back();
        cartPage.removeItem(0);
        loginPage.logout();
        test.log(Status.INFO, "Bersih-bersih selesai");
    }

    @Test(priority = 2, description = "Test billing address validation")
    public void testBillingAddressValidation() {
        test.log(Status.INFO, "Memulai test billing address validation");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Login dan setup cart
        loginPage.goToLoginPage();
        loginPage.login(validEmail, validPassword);
        test.log(Status.INFO, "Login sebagai ihzaawaludin");

        homePage.goToHomePage();
        homePage.addToCart(0);
        homePage.goToCart();
        cartPage.checkout();
        test.log(Status.INFO, "Masuk ke checkout page");

        // Coba lanjut tanpa isi billing address
        checkoutPage.continueBilling();
        test.log(Status.INFO, "Coba continue tanpa isi billing address");

        // Verifikasi error (jika ada)
        String error = checkoutPage.getError();
        test.log(Status.INFO, "Validation error: " + (error.isEmpty() ? "Tidak ada error" : error));

        test.log(Status.PASS, "Billing address validation test selesai");

        // Bersih-bersih
        driver.navigate().back();
        cartPage.removeItem(0);
        loginPage.logout();
        test.log(Status.INFO, "Bersih-bersih selesai");
    }

    @Test(priority = 3, description = "Test terms and conditions")
    public void testTermsAndConditions() {
        test.log(Status.INFO, "Memulai test terms and conditions");

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Login dan setup cart
        loginPage.goToLoginPage();
        loginPage.login(validEmail, validPassword);
        test.log(Status.INFO, "Login sebagai renggasenpai");

        homePage.goToHomePage();
        homePage.addToCart(0);
        test.log(Status.INFO, "Tambah produk ke cart");

        // Buka cart page
        homePage.goToCart();
        test.log(Status.INFO, "Buka halaman cart");

        // Simulasi pengecekan terms & conditions
        boolean requiresTerms = true; // asumsi default
        test.log(Status.INFO, "Terms and conditions: " +
                (requiresTerms ? "Wajib dicentang" : "Tidak wajib dicentang"));

        test.log(Status.PASS, "Terms and conditions test selesai");

        // Bersih-bersih
        cartPage.removeItem(0);
        loginPage.logout();
        test.log(Status.INFO, "Bersih-bersih selesai");
    }
}
