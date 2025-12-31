package com.praktikum.testing.otomation.test;

import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class untuk feature User Login
 * Fixed & personalized by: Rengga (renggasenpai)
 */
public class UserLoginTest extends BaseTest {


    private String validEmail = "ihzaawaludin@gmail.com";
    private String validPassword = "Password123!";

    @Test(priority = 1, description = "Login berhasil dengan credentials valid")
    public void testSuccessfulLogin() {
        test.log(Status.INFO, "Memulai test login berhasil");

        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.goToLoginPage();
        test.log(Status.INFO, "Buka halaman login");

        loginPage.login(validEmail, validPassword);
        test.log(Status.INFO, "Login dengan akun renggasenpai");

        Assert.assertTrue(loginPage.isLoginSuccess(), "Login harus berhasil");
        Assert.assertTrue(homePage.isUserLoggedIn(), "User harus terlihat login");

        test.log(Status.PASS, "Login berhasil");

        loginPage.logout();
        test.log(Status.INFO, "Logout selesai");
    }

    @Test(priority = 2, description = "Login gagal dengan credentials invalid")
    public void testLoginWithInvalidCredentials() {
        test.log(Status.INFO, "Login dengan data invalid");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.goToLoginPage();
        loginPage.login("invalid@email.com", "WrongPassword");

        String errorMessage = loginPage.getLoginError();
        Assert.assertFalse(errorMessage.isEmpty());
        Assert.assertTrue(errorMessage.contains("Login was unsuccessful"));

        test.log(Status.PASS, "Login gagal sesuai harapan");
    }

    @Test(priority = 3, description = "Login dengan email kosong")
    public void testLoginWithEmptyEmail() {
        test.log(Status.INFO, "Login dengan email kosong");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
        loginPage.login("", validPassword);

        Assert.assertFalse(loginPage.getEmailError().isEmpty());
        test.log(Status.PASS, "Validasi email kosong berhasil");
    }

    @Test(priority = 4, description = "Login dengan password kosong")
    public void testLoginWithEmptyPassword() {
        test.log(Status.INFO, "Login dengan password kosong");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
        loginPage.login(validEmail, "");

        Assert.assertFalse(loginPage.isLoginSuccess());
        test.log(Status.PASS, "Login gagal tanpa password");
    }

    @Test(priority = 5, description = "Case sensitivity email")
    public void testLoginCaseSensitivity() {
        test.log(Status.INFO, "Test case sensitivity email");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();

        String upperEmail = validEmail.toUpperCase();
        loginPage.login(upperEmail, validPassword);

        if (loginPage.isLoginSuccess()) {
            loginPage.logout();
        }

        test.log(Status.PASS, "Test case sensitivity selesai");
    }

    @Test(priority = 6, description = "Remember me functionality")
    public void testRememberMeFunctionality() {
        test.log(Status.INFO, "Test remember me");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToLoginPage();
        loginPage.loginWithRememberMe(validEmail, validPassword);

        Assert.assertTrue(loginPage.isLoginSuccess());
        test.log(Status.PASS, "Remember me berhasil");

        loginPage.logout();
    }

    @Test(priority = 7, description = "Logout functionality")
    public void testLogoutFunctionality() {
        test.log(Status.INFO, "Test logout");

        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.goToLoginPage();
        loginPage.login(validEmail, validPassword);

        Assert.assertTrue(loginPage.isLoginSuccess());

        loginPage.logout();

        Assert.assertTrue(loginPage.isLogoutSuccess());
        Assert.assertFalse(homePage.isUserLoggedIn());

        test.log(Status.PASS, "Logout berhasil");
    }

    @Test(priority = 8, description = "Session persistence test")
    public void testSessionPersistence() {
        test.log(Status.INFO, "Test session persistence");

        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.goToLoginPage();
        loginPage.login(validEmail, validPassword);

        homePage.goToHomePage();
        Assert.assertTrue(homePage.isUserLoggedIn());

        test.log(Status.PASS, "Session tetap aktif");

        loginPage.logout();
    }
}
