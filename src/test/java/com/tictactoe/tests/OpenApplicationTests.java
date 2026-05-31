package com.tictactoe.tests;

import com.tictactoe.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenApplicationTests extends BaseTest {

    @Test
    public void applicationShouldOpen() {

        String title =
                page.locator("[data-testid='title']")
                        .textContent();

        Assert.assertEquals(title, "Tic-Tac-Toe");
    }
}