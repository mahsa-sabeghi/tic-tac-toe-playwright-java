package com.tictactoe.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class NavigationBar {
    private final Page page;

    public NavigationBar(Page page) {
        this.page = page;
    }

    public void goToPlay() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Play")).click();
    }

    public void goToProfile() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Profile")).click();
    }

    public void goToHistory() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("History")).click();
    }

    public void logout() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log Out")).click();
    }
}