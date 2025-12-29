package com.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.qa.base.BaseTest;
import com.qa.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithRememberMe() {
        LoginPage login = new LoginPage(driver);
        login.login("admin@test.com", "password");

        Assert.assertTrue(driver.getCurrentUrl().contains("boards"));
    }
}
