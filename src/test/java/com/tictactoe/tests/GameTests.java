package com.tictactoe.tests;

import com.tictactoe.base.BaseTest;
import com.tictactoe.pages.AuthPage;
import com.tictactoe.pages.GamePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GameTests extends BaseTest {

    @Test
    public void playerCanMakeFirstMove() {
        AuthPage authPage = new AuthPage(page);
        GamePage gamePage = new GamePage(page);

        authPage.createAccount("MahsaTestUser");
        gamePage.clickCell(0);

        Assert.assertEquals(gamePage.getCellText(0), "X");
    }

@Test
public void userCanStartNewGame() {
    AuthPage authPage = new AuthPage(page);
    GamePage gamePage = new GamePage(page);

    authPage.createAccount("MahsaTestUser");

    gamePage.clickCell(0);
    gamePage.clickNewGame();

    Assert.assertEquals(gamePage.getCellText(0), "");
}

    @Test
    public void userCanResetGame() {
        AuthPage authPage = new AuthPage(page);
        GamePage gamePage = new GamePage(page);

        authPage.createAccount("MahsaTestUser");
        gamePage.clickCell(0);
        gamePage.clickReset();

        Assert.assertEquals(gamePage.getCellText(0), "");
    }

    @Test
    public void userCanChangeDifficulty() {
        AuthPage authPage = new AuthPage(page);
        GamePage gamePage = new GamePage(page);

        authPage.createAccount("MahsaTestUser");
        gamePage.selectDifficulty("hard");

        Assert.assertEquals(page.getByTestId("select-difficulty").inputValue(), "hard");
    }
}