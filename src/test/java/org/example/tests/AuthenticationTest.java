package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.AccountCreatedPage;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.example.utils.TestDataGenerator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthenticationTest extends BaseTest {

    @Test(priority = 1)
    public void testUserRegistration() {
        String name = TestDataGenerator.generateRandomName();
        String email = TestDataGenerator.generateRandomEmail();
        String password = TestDataGenerator.generateRandomPassword();

        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillSignupForm(name, email);

        loginPage.fillCompleteSignupForm(
            password, "15", "7", "1990",
            "João", "Silva", "Test Company",
            "Rua Teste, 123", "India", "São Paulo",
            "São Paulo", "01234-567", TestDataGenerator.generateRandomPhone()
        );

        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        Assert.assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed());

        accountCreatedPage.clickContinue();
        Assert.assertTrue(homePage.isUserLoggedIn());
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestDataGenerator.InvalidCredentials.INVALID_EMAIL,
                       TestDataGenerator.InvalidCredentials.INVALID_PASSWORD);

        Assert.assertTrue(loginPage.hasErrorMessage());
        Assert.assertFalse(homePage.isUserLoggedIn());
    }

    @Test(priority = 3)
    public void testEmptyLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        Assert.assertFalse(homePage.isUserLoggedIn());
    }

    @Test(priority = 4)
    public void testCompleteFlow() {
        String name = TestDataGenerator.generateRandomName();
        String email = TestDataGenerator.generateRandomEmail();
        String password = TestDataGenerator.generateRandomPassword();

        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillSignupForm(name, email);

        loginPage.fillCompleteSignupForm(
            password, "10", "5", "1995",
            "Maria", "Santos", "Tech Company",
            "Av. Principal, 456", "India", "Rio de Janeiro",
            "Rio de Janeiro", "20000-000", TestDataGenerator.generateRandomPhone()
        );

        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
        Assert.assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed());
        accountCreatedPage.clickContinue();
        Assert.assertTrue(homePage.isUserLoggedIn());

        homePage.logout();
        Assert.assertFalse(homePage.isUserLoggedIn());

        homePage.clickSignupLogin();
        loginPage.login(email, password);
        Assert.assertTrue(homePage.isUserLoggedIn());
    }
}
