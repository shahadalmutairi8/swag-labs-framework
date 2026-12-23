package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.config.Config;
import com.swaglabs.data.TestData;
import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.CheckoutCompletePage;
import com.swaglabs.pages.CheckoutInfoPage;
import com.swaglabs.pages.CheckoutOverviewPage;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;
import com.swaglabs.utils.PriceReader;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

@Feature("Checkout")
public class CheckoutTest extends BaseTest {

    private CheckoutInfoPage openCheckout() {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.addToCart(TestData.BACKPACK);

        CartPage cartPage = productsPage.openCart();

        return cartPage.checkout();
    }

    @Test(
            dataProvider = "checkoutErrors",
            dataProviderClass = TestData.class,
            groups = {"regression"}
    )
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify required checkout fields and error messages")
    public void checkoutFormErrors(
            String firstName,
            String lastName,
            String postalCode,
            String expectedError
    ) {

        CheckoutInfoPage checkoutInfoPage = openCheckout();

        checkoutInfoPage.fill(
                firstName,
                lastName,
                postalCode
        );

        String actualError =
                checkoutInfoPage.continueExpectingError();

        Assert.assertEquals(
                actualError,
                expectedError,
                "Incorrect checkout validation message"
        );
    }

    @Test(groups = {"smoke"})
    @Severity(SeverityLevel.BLOCKER)
    @Description(
            "Complete an order and verify item total, tax, " +
                    "final total, and confirmation message"
    )
    public void fullOrder() {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.BIKE_LIGHT);

        CartPage cartPage = productsPage.openCart();

        CheckoutInfoPage checkoutInfoPage =
                cartPage.checkout();

        checkoutInfoPage.fill(
                "Sara",
                "Ali",
                "42311"
        );

        CheckoutOverviewPage overviewPage =
                checkoutInfoPage.continueToOverview();

        List<Double> itemPrices =
                overviewPage.getItemPrices();

        double expectedItemTotal =
                PriceReader.round2(
                        itemPrices.stream()
                                .mapToDouble(Double::doubleValue)
                                .sum()
                );

        double actualItemTotal =
                overviewPage.getItemTotal();

        double actualTax =
                overviewPage.getTax();

        double actualTotal =
                overviewPage.getTotal();

        double expectedTax =
                PriceReader.round2(
                        expectedItemTotal * Config.TAX_RATE
                );

        double expectedTotal =
                PriceReader.round2(
                        expectedItemTotal + expectedTax
                );

        SoftAssert soft = new SoftAssert();

        soft.assertEquals(
                actualItemTotal,
                expectedItemTotal,
                0.001,
                "Incorrect item total"
        );

        soft.assertEquals(
                actualTax,
                expectedTax,
                0.001,
                "Incorrect tax amount"
        );

        soft.assertEquals(
                actualTotal,
                expectedTotal,
                0.001,
                "Incorrect order total"
        );

        soft.assertAll();

        CheckoutCompletePage completePage =
                overviewPage.finish();

        Assert.assertEquals(
                completePage.getHeader(),
                TestData.ORDER_COMPLETE_MESSAGE,
                "Incorrect order confirmation message"
        );
    }
}
