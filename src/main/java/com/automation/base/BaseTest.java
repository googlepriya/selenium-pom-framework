package com.automation.base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<String> TEST_NAME = new ThreadLocal<>();

    protected WebDriver getDriver() {
        return DRIVER.get();
    }
    protected String currentTestName() {
        String name = TEST_NAME.get();
        return name != null ? name : "unknown";
    }

    protected String driverRef() {
        WebDriver d = DRIVER.get();
        return d != null ? Integer.toHexString(System.identityHashCode(d)) : "null";
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        WebDriver webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        webDriver.get("https://the-internet.herokuapp.com/login");
        DRIVER.set(webDriver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver webDriver = DRIVER.get();
        try {
            if (webDriver != null) {
                webDriver.quit();
            }
        } finally {
            DRIVER.remove();
        }
    }
}