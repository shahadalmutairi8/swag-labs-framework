package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.data.TestData;
import com.swaglabs.model.Product;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Feature("Products")
public class ProductsTest extends BaseTest {

    // ==========================================
    // TEST 1: Verify Product Catalog
    // ==========================================

    @Test(groups = {"smoke"})
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify all six products and their expected prices")
    public void catalogMatches() {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        List<Product> actualProducts =
                productsPage.getProducts();

        Map<String, Double> expectedProducts =
                TestData.EXPECTED_PRODUCTS;

        SoftAssert soft = new SoftAssert();

        soft.assertEquals(
                actualProducts.size(),
                expectedProducts.size(),
                "Product count should be exactly "
                        + expectedProducts.size()
        );

        Map<String, Double> actualPrices =
                actualProducts.stream()
                        .collect(Collectors.toMap(
                                Product::getName,
                                Product::getPrice
                        ));

        for (Map.Entry<String, Double> entry :
                expectedProducts.entrySet()) {

            String name = entry.getKey();
            double expectedPrice = entry.getValue();

            soft.assertTrue(
                    actualPrices.containsKey(name),
                    "Missing product: " + name
            );

            if (actualPrices.containsKey(name)) {

                soft.assertEquals(
                        actualPrices.get(name).doubleValue(),
                        expectedPrice,
                        0.001,
                        "Incorrect price for: " + name
                );
            }
        }

        soft.assertAll();
    }


    // ==========================================
    // TEST 2: Verify Product Sorting
    // ==========================================

    @Test(
            dataProvider = "sortOptions",
            dataProviderClass = TestData.class,
            groups = {"regression"}
    )
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify product sorting using Java Comparator")
    public void sorting(String option) {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.sortBy(option);

        List<Product> actual =
                productsPage.getProducts();

        List<Product> expected =
                new ArrayList<>(actual);

        Comparator<Product> comparator;

        switch (option) {

            case "Name (A to Z)":

                comparator =
                        Comparator.comparing(Product::getName);
                break;

            case "Name (Z to A)":

                comparator =
                        Comparator.comparing(Product::getName)
                                .reversed();
                break;

            case "Price (low to high)":

                comparator =
                        Comparator.comparingDouble(
                                Product::getPrice
                        );
                break;

            case "Price (high to low)":

                comparator =
                        Comparator.comparingDouble(
                                Product::getPrice
                        ).reversed();
                break;

            default:

                throw new IllegalArgumentException(
                        "Unknown sort option: " + option
                );
        }

        expected.sort(comparator);

        Assert.assertEquals(
                actual,
                expected,
                "Incorrect product order for: " + option
        );
    }


    // ==========================================
    // TEST 3: Verify Product Images
    // ==========================================

    @Test(
            dataProvider = "imageUsers",
            dataProviderClass = TestData.class,
            groups = {"regression"}
    )
    @Severity(SeverityLevel.MINOR)
    @Description(
            "Verify product image uniqueness and detect duplicate images"
    )
    public void productImages(String username) {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(username);

        List<String> sources =
                productsPage.getImageSources();

        SoftAssert soft = new SoftAssert();

        // Verify image count

        soft.assertEquals(
                sources.size(),
                TestData.EXPECTED_PRODUCTS.size(),
                "Incorrect image count for user: " + username
        );

        // Verify every image source is valid

        for (int i = 0; i < sources.size(); i++) {

            String source = sources.get(i);

            soft.assertNotNull(
                    source,
                    "Image source is null for user: "
                            + username + " at index: " + i
            );

            if (source != null) {

                soft.assertFalse(
                        source.trim().isEmpty(),
                        "Image source is empty for user: "
                                + username + " at index: " + i
                );
            }
        }

        // Detect duplicate image sources

        Set<String> uniqueSources = new HashSet<>();

        int duplicateCount = 0;

        for (String source : sources) {

            if (source == null || source.trim().isEmpty()) {
                continue;
            }

            boolean isUnique = uniqueSources.add(source);

            if (!isUnique) {
                duplicateCount++;
            }

            soft.assertTrue(
                    isUnique,
                    "Duplicate image detected!"
                            + " | User: " + username
                            + " | Repeated source: " + source
            );
        }

        // Print image validation details

        System.out.println(
                "IMAGE CHECK:"
                        + " | User = " + username
                        + " | Total images = " + sources.size()
                        + " | Unique images = " + uniqueSources.size()
                        + " | Duplicate images = " + duplicateCount
        );

        // Final assertions

        soft.assertAll();
    }
}