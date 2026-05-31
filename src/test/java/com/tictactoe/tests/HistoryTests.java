package com.tictactoe.tests;

import com.tictactoe.base.BaseTest;
import com.tictactoe.pages.AuthPage;
import com.tictactoe.pages.GamePage;
import com.tictactoe.pages.HistoryPage;
import com.tictactoe.pages.NavigationBar;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HistoryTests extends BaseTest {

    @Test
public void completedGameShouldBeAddedToHistory() {
    AuthPage authPage = new AuthPage(page);
    GamePage gamePage = new GamePage(page);
    NavigationBar navBar = new NavigationBar(page);
    HistoryPage historyPage = new HistoryPage(page);

    authPage.createAccount("MahsaTestUser");

    gamePage.playUntilGameEnds();

    navBar.goToHistory();

    Assert.assertTrue(historyPage.isVisible());
    Assert.assertTrue(historyPage.getHistoryRowsCount() > 0);
}
@Test
public void userCanClearHistory() {
    AuthPage authPage = new AuthPage(page);
    GamePage gamePage = new GamePage(page);
    NavigationBar navBar = new NavigationBar(page);
    HistoryPage historyPage = new HistoryPage(page);

    authPage.createAccount("MahsaTestUser");

    gamePage.playUntilGameEnds();

    navBar.goToHistory();

    Assert.assertTrue(historyPage.getHistoryRowsCount() > 0);

    historyPage.clearHistory();

    Assert.assertEquals(historyPage.getHistoryRowsCount(), 0);
}
}