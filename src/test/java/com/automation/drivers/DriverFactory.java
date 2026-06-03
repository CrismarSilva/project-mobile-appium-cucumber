package com.automation.drivers;
import utils.ConfigReader;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigReader;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public class DriverFactory {

    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    public static AndroidDriver createDriver() {
        try {
            String appiumUrl = ConfigReader.getProperty("appiumUrl");
            String appPath = ConfigReader.getProperty("appPath");
            String deviceName = ConfigReader.getProperty("deviceName");
            String platformVersion = ConfigReader.getProperty("platformVersion");
            int commandTimeOut = Integer.parseInt(ConfigReader.getProperty("commandTimeOut"));
            int implicityWait = Integer.parseInt(ConfigReader.getProperty("implicityWait"));
            boolean noReset = Boolean.parseBoolean(ConfigReader.getProperty("noReset"));
            boolean autoGrantPermissions = Boolean.parseBoolean(ConfigReader.getProperty("autoGrantPermissions"));
            boolean ignoreHiddenApiError = Boolean.parseBoolean(ConfigReader.getProperty("ignoreHiddenApiPolicyError"));

            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setDeviceName(deviceName);
            options.setPlatformVersion(platformVersion);
            options.setApp(appPath);
            options.setNewCommandTimeout(Duration.ofSeconds(commandTimeOut));
            options.setNoReset(false);
            options.setAutoGrantPermissions(true);

            options.setCapability("appium:ignoreHiddenApiPolicyError", true);

            driver = new AndroidDriver(URI.create(appiumUrl).toURL(), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicityWait));
        } catch (MalformedURLException e) {
            System.out.println("Error" + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("FAILED TO START APPIUM" + e.getMessage());
        }
        return driver;

    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Driver closed successfully");
            } finally {
                driver = null;
            }
        }
    }
}
