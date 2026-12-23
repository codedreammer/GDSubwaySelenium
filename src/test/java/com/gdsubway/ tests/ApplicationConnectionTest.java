
package com.gdsubway.tests;

import com.gdsubway.base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ApplicationConnectionTest extends BaseTest {

    @Test
    public void verifyApplicationIsAccessible() {

        String currentUrl = driver.getCurrentUrl();

        System.out.println(
            "GD Subway URL: " + currentUrl
        );

        Assert.assertTrue(
            currentUrl.startsWith("http://localhost:3000"),
            "GD Subway application was not opened!"
        );

        System.out.println(
            "GD Subway application opened successfully."
        );
    }
}
