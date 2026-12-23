
package com.gdsubway.tests;

import com.gdsubway.base.BaseTest;
import com.gdsubway.pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initializeLoginPage() {
        loginPage = new LoginPage(driver, wait);
    }

    @Test(priority = 1)
    public void verifyLoginPageLoads() {

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/auth/login"),
            "Login page URL is incorrect!"
        );

        Assert.assertTrue(
            loginPage.isEmailFieldDisplayed(),
            "Email/Roll number field is not displayed!"
        );

        Assert.assertTrue(
            loginPage.isPasswordFieldDisplayed(),
            "Password field is not displayed!"
        );

        Assert.assertTrue(
            loginPage.isLoginButtonDisplayed(),
            "Login button is not displayed!"
        );

        System.out.println("LOGIN PAGE TEST PASSED");
    }

    @Test(priority = 2)
    public void verifyLoginFieldsAreRequired() {

        Assert.assertTrue(
            loginPage.isEmailFieldDisplayed(),
            "Email field missing!"
        );

        Assert.assertTrue(
            loginPage.isPasswordFieldDisplayed(),
            "Password field missing!"
        );

        Assert.assertEquals(
            driver.findElement(
                org.openqa.selenium.By.cssSelector(
                    "input[placeholder='example@gla.ac.in or 10-digit roll no']"
                )
            ).getAttribute("required"),
            "true",
            "Email field should be required!"
        );

        Assert.assertEquals(
            driver.findElement(
                org.openqa.selenium.By.cssSelector(
                    "input[placeholder='Enter your password']"
                )
            ).getAttribute("required"),
            "true",
            "Password field should be required!"
        );

        System.out.println("REQUIRED FIELD TEST PASSED");
    }
}
