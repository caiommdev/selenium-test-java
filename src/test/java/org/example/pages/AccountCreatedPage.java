package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountCreatedPage {

    private WebDriver driver;

    @FindBy(css = "[data-qa='account-created']")
    private WebElement accountCreatedMessage;

    @FindBy(css = "[data-qa='continue-button']")
    private WebElement continueButton;

    public AccountCreatedPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isAccountCreatedMessageDisplayed() {
        try {
            return accountCreatedMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickContinue() {
        continueButton.click();
    }

    public String getConfirmationMessage() {
        try {
            return accountCreatedMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
