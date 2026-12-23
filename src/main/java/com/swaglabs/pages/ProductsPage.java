package com.swaglabs.pages;

import com.swaglabs.model.Product;
import com.swaglabs.utils.PriceReader;
import io.qameta.allure.Step;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    private final By inventoryItems =
            By.className("inventory_item");

    private final By productName =
            By.className("inventory_item_name");

    private final By productPrice =
            By.className("inventory_item_price");

    private final By cartBadge =
            By.className("shopping_cart_badge");

    private final By sortDropdown =
            By.className("product_sort_container");

    private final By cartLink =
            By.className("shopping_cart_link");

    private final By productImage =
            By.cssSelector(".inventory_item_img img");

    private final By addToCartButton =
            By.cssSelector("button.btn_inventory");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read all products with names and prices")
    public List<Product> getProducts() {

        List<Product> products = new ArrayList<>();

        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        inventoryItems
                )
        );

        for (WebElement card : cards) {

            String name =
                    card.findElement(productName).getText();

            String priceText =
                    card.findElement(productPrice).getText();

            products.add(
                    new Product(
                            name,
                            PriceReader.read(priceText)
                    )
            );
        }

        return products;
    }

    @Step("Sort products by: {visibleText}")
    public void sortBy(String visibleText) {

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        sortDropdown
                )
        );

        new Select(dropdown).selectByVisibleText(visibleText);
    }

    @Step("Add product to cart: {name}")
    public ProductsPage addToCart(String name) {

        WebElement card = findProductCard(name);

        WebElement button =
                card.findElement(addToCartButton);

        String buttonText = button.getText();
        int badgeBefore = getCartBadgeCount();

        System.out.println(
                "ADDING: " + name
                        + " | Button before: " + buttonText
                        + " | Badge before: " + badgeBefore
        );

        if (!buttonText.equalsIgnoreCase("Add to cart")) {
            throw new IllegalStateException(
                    "Product is not available to add: " + name
            );
        }

        wait.until(
                ExpectedConditions.elementToBeClickable(button)
        ).click();

        wait.until(driver ->
                getCartBadgeCount() == badgeBefore + 1
        );

        System.out.println(
                "ADDED: " + name
                        + " | Badge after: " + getCartBadgeCount()
        );

        return this;
    }

    @Step("Get cart badge count")
    public int getCartBadgeCount() {

        List<WebElement> badges =
                driver.findElements(cartBadge);

        if (badges.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(
                badges.get(0).getText()
        );
    }

    @Step("Read actual rendered product image sources")
    public List<String> getImageSources() {

        List<WebElement> images = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        productImage
                )
        );

        // Wait until all product images are fully loaded
        wait.until(driver -> {

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            return Boolean.TRUE.equals(
                    js.executeScript(
                            "return Array.from(" +
                                    "document.querySelectorAll(" +
                                    "'.inventory_item_img img'))" +
                                    ".every(img => img.complete && " +
                                    "img.naturalWidth > 0);"
                    )
            );
        });

        List<String> sources = new ArrayList<>();

        for (WebElement image : images) {

            String source =
                    image.getDomProperty("currentSrc");

            if (source == null || source.isBlank()) {

                source = image.getDomAttribute("src");
            }

            sources.add(source);

            System.out.println(
                    "PRODUCT IMAGE SOURCE: " + source
            );
        }

        System.out.println(
                "TOTAL IMAGES: " + sources.size()
        );

        return sources;
    }

    @Step("Open shopping cart")
    public CartPage openCart() {

        WebElement cart = wait.until(
                ExpectedConditions.elementToBeClickable(cartLink)
        );

        cart.click();

        wait.until(
                ExpectedConditions.urlContains("cart.html")
        );

        return new CartPage(driver);
    }

    private WebElement findProductCard(String name) {

        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        inventoryItems
                )
        );

        for (WebElement card : cards) {

            String actualName =
                    card.findElement(productName).getText();

            if (actualName.equals(name)) {
                return card;
            }
        }

        throw new IllegalArgumentException(
                "Product not found: " + name
        );
    }
}