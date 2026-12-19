package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.*;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;

public class AccountTest extends BaseTest{
	LoginPage loginPage;
	@BeforeMethod(alwaysRun = true)
    public void initPages() {
        loginPage = new LoginPage(getDriver());
    }

    @Test(groups = { "smoke", "regression" })
    public void validLoginShowsSuccessBanner() {
        loginPage.loginAs("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(loginPage.getFlashMessage().contains("You logged into a secure area!"));
    }

}
