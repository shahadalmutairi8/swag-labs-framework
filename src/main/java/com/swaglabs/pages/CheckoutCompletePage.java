package com.swaglabs.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutCompletePage extends BasePage {

    private final By completeHeader =
            By.className("complete-header");

    private final By backHomeButton =
            By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    @Step("Read checkout completion header")
    public String getHeader() {

        wait.until(
                ExpectedConditions.urlContains(
                        "checkout-complete.html"
                )
        );

        return text(completeHeader);
    }

    @Step("Return to products page")
    public ProductsPage backHome() {

        click(backHomeButton);

        wait.until(
                ExpectedConditions.urlContains(
                        "inventory.html"
                )
        );

        return new ProductsPage(driver);
    }
}
