package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class LoginPage {

    private WebDriver driver;

    @FindBy(name = "name")
    private WebElement signupNameField;

    @FindBy(css = "[data-qa='signup-email']")
    private WebElement signupEmailField;

    @FindBy(css = "[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(css = "[data-qa='login-email']")
    private WebElement loginEmailField;

    @FindBy(css = "[data-qa='login-password']")
    private WebElement loginPasswordField;

    @FindBy(css = "[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(css = "p[style*='color: red']")
    private WebElement errorMessage;

    @FindBy(id = "id_gender1")
    private WebElement genderMr;

    @FindBy(id = "id_gender2")
    private WebElement genderMrs;

    @FindBy(css = "[data-qa='password']")
    private WebElement passwordField;

    @FindBy(css = "[data-qa='days']")
    private WebElement dayDropdown;

    @FindBy(css = "[data-qa='months']")
    private WebElement monthDropdown;

    @FindBy(css = "[data-qa='years']")
    private WebElement yearDropdown;

    @FindBy(css = "[data-qa='first_name']")
    private WebElement firstNameField;

    @FindBy(css = "[data-qa='last_name']")
    private WebElement lastNameField;

    @FindBy(css = "[data-qa='company']")
    private WebElement companyField;

    @FindBy(css = "[data-qa='address']")
    private WebElement addressField;

    @FindBy(css = "[data-qa='country']")
    private WebElement countryDropdown;

    @FindBy(css = "[data-qa='state']")
    private WebElement stateField;

    @FindBy(css = "[data-qa='city']")
    private WebElement cityField;

    @FindBy(css = "[data-qa='zipcode']")
    private WebElement zipcodeField;

    @FindBy(css = "[data-qa='mobile_number']")
    private WebElement mobileNumberField;

    @FindBy(css = "[data-qa='create-account']")
    private WebElement createAccountButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void fillSignupForm(String name, String email) {
        signupNameField.sendKeys(name);
        signupEmailField.sendKeys(email);
        signupButton.click();
    }

    public void login(String email, String password) {
        loginEmailField.sendKeys(email);
        loginPasswordField.sendKeys(password);
        loginButton.click();
    }

    public void fillCompleteSignupForm(String password, String day, String month, String year,
                                     String firstName, String lastName, String company,
                                     String address, String country, String state,
                                     String city, String zipcode, String mobile) {

        genderMr.click();
        passwordField.sendKeys(password);
        new Select(dayDropdown).selectByValue(day);
        new Select(monthDropdown).selectByValue(month);
        new Select(yearDropdown).selectByValue(year);
        firstNameField.sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        companyField.sendKeys(company);
        addressField.sendKeys(address);
        new Select(countryDropdown).selectByValue(country);
        stateField.sendKeys(state);
        cityField.sendKeys(city);
        zipcodeField.sendKeys(zipcode);
        mobileNumberField.sendKeys(mobile);
        createAccountButton.click();
    }

    public String getErrorMessage() {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean hasErrorMessage() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
