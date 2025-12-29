package com.qa.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.qa.base.BaseTest;
import com.qa.pages.LoginPage;

public class ViewerPermissionTest extends BaseTest {

    @Test
    public void viewerCannotEditBoard() {
        LoginPage login = new LoginPage(driver);
        login.login("viewer@test.com", "password");

        boolean editVisible =
                driver.findElements(By.id("editBoard")).size() > 0;

        Assert.assertFalse(editVisible);
    }
}
