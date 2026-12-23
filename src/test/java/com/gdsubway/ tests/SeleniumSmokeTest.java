
package com.gdsubway.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SeleniumSmokeTest {

    private WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void verifyChromeLaunch() {

        driver.get("https://www.selenium.dev");

        String title = driver.getTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(
            title.contains("Selenium"),
            "Selenium website title verification failed!"
        );

        System.out.println("Chrome automation test passed!");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
