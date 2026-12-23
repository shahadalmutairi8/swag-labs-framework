package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.data.TestData;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(groups = {"smoke"})
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify successful login with valid credentials")
    public void validLogin() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.loginAs(TestData.STANDARD_USER);

        Assert.assertTrue(
                getDriver().getCurrentUrl().contains("inventory.html"),
                "Login failed: Inventory page was not opened"
        );
    }

    @Test(
            dataProvider = "loginErrors",
            dataProviderClass = TestData.class,
            groups = {"regression"}
    )
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify login error messages for invalid credentials")
    public void loginErrors(
            String username,
            String password,
            String expectedError
    ) {

        LoginPage loginPage = new LoginPage(getDriver());

        String actualError =
                loginPage.loginExpectingError(username, password);

        Assert.assertEquals(
                actualError,
                expectedError,
                "Incorrect login error message for user: " + username
        );
    }
}
