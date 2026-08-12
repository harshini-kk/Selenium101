package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class ConnectionTest extends BaseTest {

    @Test
    public void testConnection() {

        driver.get(
            "https://www.testmuai.com/selenium-playground/"
        );

        System.out.println(
            "Page Title: " + driver.getTitle()
        );

        System.out.println(
            "Current URL: " + driver.getCurrentUrl()
        );
    }
}