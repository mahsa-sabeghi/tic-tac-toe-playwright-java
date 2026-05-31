package com.tictactoe.tests;

import com.tictactoe.base.BaseTest;
import com.tictactoe.pages.AuthPage;
import com.tictactoe.pages.SettingsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SettingsTests extends BaseTest {

    @Test
    public void userCanSwitchLanguageToPersian() {
        AuthPage authPage = new AuthPage(page);
        SettingsPage settings = new SettingsPage(page);

        authPage.createAccount("MahsaTestUser");
        settings.switchToPersian();

        Assert.assertEquals(page.getByTestId("select-language").inputValue(), "fa");
    }

    @Test
    public void userCanToggleTheme() {
        AuthPage authPage = new AuthPage(page);
        SettingsPage settings = new SettingsPage(page);

        authPage.createAccount("MahsaTestUser");
        settings.toggleTheme();

        Assert.assertTrue(page.getByTestId("btn-theme").isVisible());
    }
}