package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void validLoginShowsSuccessBanner() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(
            loginPage.getFlashMessage().contains("You logged into a secure area!"),
            "Expected successful login banner"
        );
    }
}