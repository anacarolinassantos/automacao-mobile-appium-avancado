package com.test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.junit.Before;
import org.junit.BeforeClass;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Hooks {

    private static AppiumDriver driver;

    public static String platform = "";

    public static void validateDriver() throws MalformedURLException {
        platform = System.getProperty("plataforma");
        System.out.println("Sua plataforma é: " + platform);

        if (platform.equals("android")) {
            final var capabilities = new DesiredCapabilities();
            capabilities.setCapability("app", "/home/ana/Ana/appium-avancado-qafood/apps/qazandofood.apk");
            capabilities.setCapability("deviceName", "emulator-5554");
            capabilities.setCapability("platformName", "Android");
            driver = new AndroidDriver(new URL("http://localhost:4723/wd/hub"), capabilities);
            driver.manage().timeouts().implicitlyWait(Duration.ofDays(10));

        } else if (platform.equals("ios")) {
            final var capabilities = new DesiredCapabilities();
            capabilities.setCapability("app", "/home/ana/Ana/appium-avancado-qafood/apps/qazandofood.apk");
            capabilities.setCapability("deviceName", "iPhone 7 Pro");
            capabilities.setCapability("platformName", "IOS");
            capabilities.setCapability("platformVersion", "16.2");
            capabilities.setCapability("automationName", "XCUITest");
            capabilities.setCapability("resetKeyboard", true);
            capabilities.setCapability("unicodeKeyboard", true);
            driver = new IOSDriver(new URL("http://localhost:4723/wd/hub"), capabilities);
            driver.manage().timeouts().implicitlyWait(Duration.ofDays(10));

        } else if (platform.equals("devicefarm")) {
            final var capabilities = new DesiredCapabilities();
            capabilities.setCapability("browserstack.user", "seuuser");
            capabilities.setCapability("browserstack.key", "suakey");
            capabilities.setCapability("app", "bs://44ff73dea22d9887fef5d025889871525df95b76");
            capabilities.setCapability("device", "Google Pixel 3");
            capabilities.setCapability("os_version", "9.0");
            driver = new AndroidDriver(new URL("http://hub.browserstack.com/wd/hub"), capabilities);
        } else {
            System.out.println("Plataforma não encontrada. Utilize android ou ios");
        }
    }

    public static AppiumDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @BeforeClass
    public static void startProject() throws MalformedURLException {
        if (getDriver() != null) {
            getDriver().manage();
        } else {
            validateDriver();
        }
    }
}

