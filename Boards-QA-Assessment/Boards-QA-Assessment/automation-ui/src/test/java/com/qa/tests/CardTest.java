package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import com.qa.base.BaseTest;
import com.qa.pages.LoginPage;

public class CardTest extends BaseTest {

    @Test
    public void moveCard() {
        LoginPage login = new LoginPage(driver);
        login.login("member@test.com", "password");

        Actions actions = new Actions(driver);
        actions.dragAndDrop(
                driver.findElement(By.id("card1")),
                driver.findElement(By.id("doneColumn"))
        ).perform();
    }
}
