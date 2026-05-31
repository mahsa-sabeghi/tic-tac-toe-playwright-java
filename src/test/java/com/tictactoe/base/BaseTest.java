package com.tictactoe.base;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Paths;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeMethod
    public void setup() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
        new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(1000)
        );

        page = browser.newPage();

        String filePath = Paths.get("index.html")
                .toAbsolutePath()
                .toUri()
                .toString();

        page.navigate(filePath);
        page.evaluate("() => localStorage.clear()");
        page.reload();
    }

    @AfterMethod
    public void teardown() {

        browser.close();
        playwright.close();
    }
}