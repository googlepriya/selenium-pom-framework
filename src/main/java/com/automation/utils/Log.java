package com.automation.utils;

import java.time.Instant;
import org.testng.ITestContext;

public final class Log {
    private Log() {}

    public static synchronized void info(String testName, String driverRef, String message) {
        Thread t = Thread.currentThread();
        System.out.printf(
            "%s [thread=%d:%s] [test=%s] [driver=%s] %s%n",
            Instant.now(),
            t.threadId(),
            t.getName(),
            testName,
            driverRef,
            message
        );
    }

    public static String testName(ITestContext context) {
        return (context != null && context.getCurrentXmlTest() != null)
            ? context.getCurrentXmlTest().getName()
            : "direct-run";
    }
}