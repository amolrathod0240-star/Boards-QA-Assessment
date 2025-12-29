package com.qa.tests;

import org.testng.annotations.Test;
import com.qa.base.BaseTest;
import com.qa.pages.BoardPage;
import com.qa.pages.LoginPage;

public class BoardTest extends BaseTest {

    @Test
    public void createAndArchiveBoard() {
        LoginPage login = new LoginPage(driver);
        login.login("member@test.com", "password");

        BoardPage board = new BoardPage(driver);
        board.createBoard("Sprint Board");
        board.archiveBoard();
    }
}
