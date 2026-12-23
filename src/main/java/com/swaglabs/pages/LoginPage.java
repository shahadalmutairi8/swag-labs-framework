package com.swaglabs.pages;

import com.swaglabs.config.Config;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Swag Labs login page")
    public void open() {
        driver.get(Config.BASE_URL);
    }

    @Step("Login as user: {user}")
    public ProductsPage loginAs(String user) {
        type(usernameInput, user);
        type(passwordInput, Config.PASSWORD);
        click(loginButton);

        return new ProductsPage(driver);
    }

    @Step("Attempt login with user: {user}")
    public String loginExpectingError(
            String user,
            String password
    ) {
        type(usernameInput, user);
        type(passwordInput, password);
        click(loginButton);

        return text(errorMessage);
    }
}
