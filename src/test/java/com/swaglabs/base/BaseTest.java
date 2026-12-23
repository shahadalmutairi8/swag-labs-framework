package com.swaglabs.base;

import com.swaglabs.config.Config;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.Map;

public class BaseTest {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        WebDriver driver;

        switch (Config.browser().toLowerCase()) {

            case "chrome":

                ChromeOptions chromeOptions =
                        new ChromeOptions();

                chromeOptions.addArguments(
                        "--window-size=1920,1080",
                        "--disable-notifications"
                );

                // Disable Chrome password manager and autofill
                chromeOptions.setExperimentalOption(
                        "prefs",
                        Map.of(
                                "credentials_enable_service", false,
                                "profile.password_manager_enabled", false,
                                "profile.password_manager_leak_detection", false,
                                "autofill.profile_enabled", false,
                                "autofill.credit_card_enabled", false
                        )
                );

                if (Config.headless()) {
                    chromeOptions.addArguments(
                            "--headless=new"
                    );
                }

                driver = new ChromeDriver(chromeOptions);
                break;

            case "edge":

                EdgeOptions edgeOptions =
                        new EdgeOptions();

                edgeOptions.addArguments(
                        "--window-size=1920,1080",
                        "--disable-notifications"
                );

                if (Config.headless()) {
                    edgeOptions.addArguments(
                            "--headless=new"
                    );
                }

                driver = new EdgeDriver(edgeOptions);
                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + Config.browser()
                );
        }

        DRIVER.set(driver);

        driver.manage().window().setSize(
                new Dimension(1920, 1080)
        );

        driver.get(Config.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        WebDriver driver = DRIVER.get();

        try {

            if (driver != null) {
                driver.quit();
            }

        } finally {

            DRIVER.remove();
        }
    }
}
