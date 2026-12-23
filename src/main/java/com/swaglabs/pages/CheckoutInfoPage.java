package com.swaglabs.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutInfoPage extends BasePage {

    private final By firstName =
            By.id("first-name");

    private final By lastName =
            By.id("last-name");

    private final By postalCode =
            By.id("postal-code");

    private final By continueButton =
            By.id("continue");

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);

        wait.until(
                ExpectedConditions.urlContains(
                        "checkout-step-one.html"
                )
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        firstName
                )
        );
    }

    @Step("Fill checkout information")
    public void fill(String first, String last, String zip) {

        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);

        wait.until(d ->
                first.equals(
                        d.findElement(firstName)
                                .getDomProperty("value")
                )
                        &&
                        last.equals(
                                d.findElement(lastName)
                                        .getDomProperty("value")
                        )
                        &&
                        zip.equals(
                                d.findElement(postalCode)
                                        .getDomProperty("value")
                        )
        );
    }

    @Step("Continue to checkout overview")
    public CheckoutOverviewPage continueToOverview() {

        click(continueButton);

        wait.until(d ->
                d.getCurrentUrl().contains(
                        "checkout-step-two.html"
                )
                        ||
                        d.findElements(errorMessage)
                                .stream()
                                .anyMatch(e -> e.isDisplayed())
        );

        if (!driver.getCurrentUrl().contains(
                "checkout-step-two.html"
        )) {
            throw new IllegalStateException(
                    "Checkout validation error: "
                            + text(errorMessage)
            );
        }

        return new CheckoutOverviewPage(driver);
    }

    @Step("Continue and read validation error")
    public String continueExpectingError() {

        click(continueButton);

        return text(errorMessage);
    }
}