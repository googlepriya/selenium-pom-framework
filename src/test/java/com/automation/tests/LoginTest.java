package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void initPages() {
    	loginPage = new LoginPage(getDriver());    }

    @Test(groups = { "smoke", "regression" })
    public void validLoginShowsSuccessBanner() {
        loginPage.loginAs("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(loginPage.getFlashMessage().contains("You logged into a secure area!"));
    }

    @Test(groups = { "regression" })
    public void invalidPasswordShowsErrorBanner() {
        loginPage.loginAs("tomsmith", "WrongPassword!");
        Assert.assertTrue(loginPage.getFlashMessage().contains("Your password is invalid!"));
    }

    @Test(groups = { "regression", "wip" })
    public void emptyUsernameValidation() {
        loginPage.loginAs("", "SuperSecretPassword!");
        Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"));
    }
}