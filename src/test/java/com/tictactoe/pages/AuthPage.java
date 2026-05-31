package com.tictactoe.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AuthPage {

    private final Page page;

    public AuthPage(Page page) {
        this.page = page;
    }

    public void enterName(String name) {
        page.getByTestId("input-name").fill(name);
    }

    public void clickCreateAccount() {
        page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Create Account")
        ).click();
    }

    public void clickLoginLink() {
        page.getByText("Already have an account? Log in").click();
    }

    public void clickCreateAccountLink() {
        page.getByText("New player? Create an account").click();
    }

    public void clickLoginButton() {
        page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Log In")
        ).click();
    }

    public void createAccount(String name) {
        enterName(name);
        clickCreateAccount();
    }

    public void login(String name) {
        clickLoginLink();
        enterName(name);
        clickLoginButton();
    }

    public String getErrorMessage() {
        return page.locator("[role='alert']").textContent().trim();
    }
}