package com.swaglabs.pages;

import com.swaglabs.config.Config;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(Config.TIMEOUT_SECONDS)
        );
    }

    @Step("Click element: {locator}")
    protected void click(By locator) {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );

        element.click();
    }

    @Step("Type text into element: {locator}")
    protected void type(By locator, String value) {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );

        element.click();
        element.clear();

        if (!value.isEmpty()) {
            element.sendKeys(value);
        }

        String actualValue = element.getDomProperty("value");

        System.out.println(
                "INPUT: " + locator
                        + " | Expected length: " + value.length()
                        + " | Actual length: "
                        + (actualValue == null
                        ? "null"
                        : actualValue.length())
        );

        wait.withMessage(
                () -> "Input value did not match for: " + locator
        ).until(d -> value.equals(
                d.findElement(locator).getDomProperty("value")
        ));
    }

    @Step("Read text from element: {locator}")
    protected String text(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    @Step("Check element visibility: {locator}")
    protected boolean isVisible(By locator) {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            ).isDisplayed();

        } catch (TimeoutException e) {

            return false;
        }
    }
}