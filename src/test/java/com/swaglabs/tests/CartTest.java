package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.data.TestData;
import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

@Feature("Cart")
public class CartTest extends BaseTest {

    @Test(groups = {"regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Description(
            "Add three products, remove one, and verify cart contents"
    )
    public void cartOperations() {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.BIKE_LIGHT);
        productsPage.addToCart(TestData.ONESIE);

        SoftAssert soft = new SoftAssert();

        soft.assertEquals(
                productsPage.getCartBadgeCount(),
                TestData.EXPECTED_CART_COUNT_BEFORE_REMOVAL,
                "Cart badge should show three items"
        );

        CartPage cartPage = productsPage.openCart();

        List<String> itemsBeforeRemoval =
                cartPage.getItemNames();

        soft.assertEquals(
                itemsBeforeRemoval.size(),
                TestData.EXPECTED_CART_COUNT_BEFORE_REMOVAL,
                "Cart should contain three items before removal"
        );

        soft.assertTrue(
                itemsBeforeRemoval.contains(TestData.BIKE_LIGHT),
                "Bike Light should exist in cart before removal"
        );

        cartPage.remove(TestData.BIKE_LIGHT);

        List<String> remainingItems =
                cartPage.getItemNames();

        soft.assertEquals(
                remainingItems.size(),
                TestData.EXPECTED_CART_COUNT_AFTER_REMOVAL,
                "Cart should contain two items after removal"
        );

        soft.assertFalse(
                remainingItems.contains(TestData.BIKE_LIGHT),
                "Removed product is still in cart"
        );

        soft.assertTrue(
                remainingItems.contains(TestData.BACKPACK),
                "Backpack is missing from cart"
        );

        soft.assertTrue(
                remainingItems.contains(TestData.ONESIE),
                "Onesie is missing from cart"
        );

        getDriver().navigate().back();

        soft.assertEquals(
                productsPage.getCartBadgeCount(),
                TestData.EXPECTED_CART_COUNT_AFTER_REMOVAL,
                "Cart badge should show two items after removal"
        );

        soft.assertAll();
    }
}