package com.automation.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.utils.Log;

public class LoginTest extends BaseTest {
    private LoginPage loginPage() {
    	WebDriver driver = getDriver();
    	if (driver == null) {
            throw new IllegalStateException(
                "WebDriver is null on thread " + Thread.currentThread().getName()
                    + ". Verify BaseTest @BeforeMethod(alwaysRun = true) runs before the test."
            );
        }
        return new LoginPage(driver);
    }

    

    @Test(groups = { "smoke", "regression" })
    public void validLoginShowsSuccessBanner() {
    	Log.info(currentTestName(), driverRef(), "RUN LoginTest.validLoginShowsSuccessBanner");
    	LoginPage page = loginPage();
        page.loginAs("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(page.getFlashMessage().contains("You logged into a secure area!"));
    }

    @Test(groups = { "regression" })
    public void invalidPasswordShowsErrorBanner() {
    	Log.info(currentTestName(), driverRef(), "RUN LoginTest.invalidPasswordBanner");
    	LoginPage page = loginPage();

        page.loginAs("tomsmith", "WrongPassword!");
        Assert.assertTrue(page.getFlashMessage().contains("Your password is invalid!"));
    }

    @Test(groups = { "regression", "wip" })
    public void emptyUsernameValidation() {
    	Log.info(currentTestName(), driverRef(), "RUN LoginTest.inValidUsernameBanner");
    	LoginPage page = loginPage();

        page.loginAs("", "SuperSecretPassword!");
        Assert.assertTrue(page.getFlashMessage().contains("Your username is invalid!"));
    }
}