package com.tictactoe.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HistoryPage {

    private final Page page;

    public HistoryPage(Page page) {
        this.page = page;
    }

    public boolean isVisible() {
        return page.getByTestId("view-history").isVisible();
    }

    public int getHistoryRowsCount() {
        return page.locator("[data-testid^='history-row-']").count();
    }

    public String getFirstResult() {
        return page.getByTestId("history-result-0").textContent().trim();
    }

    public String getFirstDifficulty() {
        return page.getByTestId("history-difficulty-0").textContent().trim();
    }

    public void clearHistory() {
    page.onceDialog(dialog -> dialog.accept());

    page.getByRole(
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Clear History")
    ).click();
    }
}