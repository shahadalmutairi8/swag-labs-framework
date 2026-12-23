package com.swaglabs.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private final By cartItems =
            By.className("cart_item");

    private final By itemName =
            By.className("inventory_item_name");

    private final By removeButton =
            By.cssSelector("button.cart_button");

    private final By checkoutButton =
            By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Get all item names from cart")
    public List<String> getItemNames() {

        wait.until(
                ExpectedConditions.urlContains("cart.html")
        );

        List<WebElement> items = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        cartItems
                )
        );

        List<String> names = new ArrayList<>();

        for (WebElement item : items) {
            names.add(
                    item.findElement(itemName).getText()
            );
        }

        return names;
    }

    @Step("Remove product from cart: {name}")
    public void remove(String name) {

        wait.until(
                ExpectedConditions.urlContains("cart.html")
        );

        List<WebElement> items = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        cartItems
                )
        );

        for (WebElement item : items) {

            String actualName =
                    item.findElement(itemName).getText();

            if (actualName.equals(name)) {

                WebElement button =
                        item.findElement(removeButton);

                wait.until(
                        ExpectedConditions.elementToBeClickable(button)
                ).click();

                wait.until(currentDriver ->
                        currentDriver.findElements(itemName)
                                .stream()
                                .noneMatch(element ->
                                        element.getText().equals(name))
                );

                return;
            }
        }

        throw new IllegalArgumentException(
                "Product not found in cart: " + name
        );
    }

    @Step("Proceed to checkout")
    public CheckoutInfoPage checkout() {

        wait.until(
                ExpectedConditions.urlContains("cart.html")
        );

        click(checkoutButton);

        wait.until(
                ExpectedConditions.urlContains(
                        "checkout-step-one.html"
                )
        );

        return new CheckoutInfoPage(driver);
    }
}