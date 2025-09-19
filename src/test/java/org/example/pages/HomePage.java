package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    private WebDriver driver;

    @FindBy(linkText = "Signup / Login")
    private WebElement signupLoginLink;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    @FindBy(css = ".navbar-nav li:nth-child(10) a")
    private WebElement loggedInAsUsername;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickSignupLogin() {
        signupLoginLink.click();
    }

    public boolean isUserLoggedIn() {
        try {
            return loggedInAsUsername.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoggedInUsername() {
        if (isUserLoggedIn()) {
            return loggedInAsUsername.getText().replace("Logged in as ", "");
        }
        return "";
    }

    public void logout() {
        if (isUserLoggedIn()) {
            logoutLink.click();
        }
    }
}
