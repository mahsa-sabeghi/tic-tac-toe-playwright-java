package com.tictactoe.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class SettingsPage {
    private final Page page;

    public SettingsPage(Page page) {
        this.page = page;
    }

    public void switchToPersian() {
        page.getByTestId("select-language").selectOption("fa");
    }

    public void switchToEnglish() {
        page.getByTestId("select-language").selectOption("en");
    }

    public void toggleTheme() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(java.util.regex.Pattern.compile("Theme.*|Dark|Light"))).click();
    }
}