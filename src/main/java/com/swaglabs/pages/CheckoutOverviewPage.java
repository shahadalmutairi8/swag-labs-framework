package com.swaglabs.pages;

import com.swaglabs.utils.PriceReader;
import io.qameta.allure.Step;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    private final By itemPrices =
            By.cssSelector(".cart_item .inventory_item_price");

    private final By itemTotal =
            By.className("summary_subtotal_label");

    private final By tax =
            By.className("summary_tax_label");

    private final By total =
            By.className("summary_total_label");

    private final By finishButton =
            By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    @Step("Get item total")
    public double getItemTotal() {
        return PriceReader.read(text(itemTotal));
    }

    @Step("Get tax")
    public double getTax() {
        return PriceReader.read(text(tax));
    }

    @Step("Get order total")
    public double getTotal() {
        return PriceReader.read(text(total));
    }

    @Step("Get individual item prices")
    public List<Double> getItemPrices() {

        wait.until(
                ExpectedConditions.urlContains(
                        "checkout-step-two.html"
                )
        );

        List<Double> prices = new ArrayList<>();

        List<WebElement> elements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        itemPrices
                )
        );

        for (WebElement element : elements) {
            prices.add(
                    PriceReader.read(element.getText())
            );
        }

        return prices;
    }

    @Step("Finish checkout")
    public CheckoutCompletePage finish() {

        wait.until(
                ExpectedConditions.urlContains(
                        "checkout-step-two.html"
                )
        );

        click(finishButton);

        wait.until(
                ExpectedConditions.urlContains(
                        "checkout-complete.html"
                )
        );

        return new CheckoutCompletePage(driver);
    }
}
