package com.tictactoe.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProfilePage {
    private final Page page;

    public ProfilePage(Page page) {
        this.page = page;
    }

    public void updateName(String name) {
        page.getByTestId("input-profile-name").fill(name);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save Changes")).click();
    }

    public void deleteAccount() {
    page.onceDialog(dialog -> dialog.accept());

    page.getByRole(
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Delete Account")
    ).click();
}
}