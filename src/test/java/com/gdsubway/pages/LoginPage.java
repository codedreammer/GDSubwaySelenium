
package com.gdsubway.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Login page locators
    private final By emailField = By.cssSelector(
        "input[placeholder='example@gla.ac.in or 10-digit roll no']"
    );

    private final By passwordField = By.cssSelector(
        "input[placeholder='Enter your password']"
    );

    private final By loginButton = By.cssSelector(
        "button[type='submit']"
    );

    // Constructor
    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Verify login page elements
    public boolean isEmailFieldDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(emailField)
        ).isDisplayed();
    }

    public boolean isPasswordFieldDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        ).isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(loginButton)
        ).isDisplayed();
    }

    // Enter email or roll number
    public void enterEmailOrRollNumber(String email) {
        WebElement field = wait.until(
            ExpectedConditions.visibilityOfElementLocated(emailField)
        );

        field.clear();
        field.sendKeys(email);
    }

    // Enter password
    public void enterPassword(String password) {
        WebElement field = wait.until(
            ExpectedConditions.visibilityOfElementLocated(passwordField)
        );

        field.clear();
        field.sendKeys(password);
    }

    // Click login
    public void clickLogin() {
        wait.until(
            ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    // Complete login action
    public void login(String email, String password) {
        enterEmailOrRollNumber(email);
        enterPassword(password);
        clickLogin();
    }
}
