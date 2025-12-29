package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BoardPage {

    WebDriver driver;

    By newBoard = By.id("newBoard");
    By boardName = By.id("boardName");
    By save = By.id("saveBoard");
    By archive = By.id("archiveBoard");

    public BoardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void createBoard(String name) {
        driver.findElement(newBoard).click();
        driver.findElement(boardName).sendKeys(name);
        driver.findElement(save).click();
    }

    public void archiveBoard() {
        driver.findElement(archive).click();
    }
}
