package com.swaglabs.data;

import com.swaglabs.config.Config;
import org.testng.annotations.DataProvider;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class TestData {

    private TestData() {
    }

    // ==========================================
    // USERS
    // ==========================================

    public static final String STANDARD_USER =
            "standard_user";

    public static final String PROBLEM_USER =
            "problem_user";

    public static final String LOCKED_OUT_USER =
            "locked_out_user";


    // ==========================================
    // PASSWORD
    // ==========================================

    public static final String PASSWORD =
            Config.PASSWORD;


    // ==========================================
    // PRODUCTS
    // ==========================================

    public static final String BACKPACK =
            "Sauce Labs Backpack";

    public static final String BIKE_LIGHT =
            "Sauce Labs Bike Light";

    public static final String ONESIE =
            "Sauce Labs Onesie";


    // ==========================================
    // CART
    // ==========================================

    public static final int EXPECTED_CART_COUNT_BEFORE_REMOVAL = 3;

    public static final int EXPECTED_CART_COUNT_AFTER_REMOVAL = 2;


    // ==========================================
    // CHECKOUT
    // ==========================================

    public static final String ORDER_COMPLETE_MESSAGE =
            "Thank you for your order!";


    // ==========================================
    // EXPECTED PRODUCT PRICES
    // ==========================================

    public static final Map<String, Double> EXPECTED_PRODUCTS =
            createExpectedProducts();

    private static Map<String, Double> createExpectedProducts() {

        Map<String, Double> products =
                new LinkedHashMap<>();

        products.put(BACKPACK, 29.99);
        products.put(BIKE_LIGHT, 9.99);
        products.put("Sauce Labs Bolt T-Shirt", 15.99);
        products.put("Sauce Labs Fleece Jacket", 49.99);
        products.put(ONESIE, 7.99);
        products.put(
                "Test.allTheThings() T-Shirt (Red)",
                15.99
        );

        return Collections.unmodifiableMap(products);
    }


    // ==========================================
    // LOGIN ERROR DATA PROVIDER
    // ==========================================

    @DataProvider(name = "loginErrors", parallel = true)
    public static Object[][] loginErrors() {

        return new Object[][]{

                {
                        "",
                        "",
                        "Epic sadface: Username is required"
                },

                {
                        STANDARD_USER,
                        "",
                        "Epic sadface: Password is required"
                },

                {
                        STANDARD_USER,
                        "wrong_pass",
                        "Epic sadface: Username and password do not match any user in this service"
                },

                {
                        LOCKED_OUT_USER,
                        PASSWORD,
                        "Epic sadface: Sorry, this user has been locked out."
                }
        };
    }


    // ==========================================
    // PRODUCT SORTING DATA PROVIDER
    // ==========================================

    @DataProvider(name = "sortOptions", parallel = true)
    public static Object[][] sortOptions() {

        return new Object[][]{

                {"Name (A to Z)"},

                {"Name (Z to A)"},

                {"Price (low to high)"},

                {"Price (high to low)"}
        };
    }


    // ==========================================
    // PRODUCT IMAGE USERS DATA PROVIDER
    // ==========================================

    @DataProvider(name = "imageUsers", parallel = true)
    public static Object[][] imageUsers() {

        return new Object[][]{

                {STANDARD_USER},

                {PROBLEM_USER}
        };
    }


    // ==========================================
    // CHECKOUT VALIDATION DATA PROVIDER
    // ==========================================

    @DataProvider(name = "checkoutErrors", parallel = true)
    public static Object[][] checkoutErrors() {

        return new Object[][]{

                {
                        "",
                        "",
                        "",
                        "Error: First Name is required"
                },

                {
                        "Sara",
                        "",
                        "",
                        "Error: Last Name is required"
                },

                {
                        "Sara",
                        "Ali",
                        "",
                        "Error: Postal Code is required"
                }
        };
    }
}