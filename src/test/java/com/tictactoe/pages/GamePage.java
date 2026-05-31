package com.tictactoe.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class GamePage {
    private final Page page;

    public GamePage(Page page) {
        this.page = page;
    }

    public Locator cell(int index) {
        return page.getByTestId("cell-" + index);
    }

    public void clickCell(int index) {
        cell(index).click();
    }

    public String getCellText(int index) {
        return cell(index).textContent().trim();
    }

    public void selectDifficulty(String level) {
        page.getByTestId("select-difficulty").selectOption(level);
    }

    public void clickNewGame() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("New Game")).click();
    }

    public void clickReset() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Reset")).click();
    }

    public void clickHint() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Get Hint")).click();
    }

    public boolean isVisible() {
        return page.getByTestId("view-play").isVisible();
    }
public String getStatusText() {
    return page.getByTestId("status").textContent().trim();
}

public void playWinningGameOnEasyMode() {
    selectDifficulty("easy");

    clickCell(0);
    page.waitForTimeout(500);

    clickCell(3);
    page.waitForTimeout(500);

    clickCell(4);
    page.waitForTimeout(500);

    clickCell(5);
    page.waitForTimeout(500);
}
    public void playUntilGameEnds() {
    for (int i = 0; i < 9; i++) {
        if (!cell(i).isDisabled() && getCellText(i).isEmpty()) {
            clickCell(i);
            page.waitForTimeout(700);
        }

        if (page.getByText("You win!").isVisible()
                || page.getByText("Computer wins.").isVisible()
                || page.getByText("Draw.").isVisible()) {
            break;
        }
    }
}
}