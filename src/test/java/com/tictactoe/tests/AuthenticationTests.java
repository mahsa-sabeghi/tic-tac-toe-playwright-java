package com.tictactoe.tests;

import com.tictactoe.base.BaseTest;
import com.tictactoe.pages.AuthPage;
import com.tictactoe.pages.NavigationBar;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthenticationTests extends BaseTest {

    @Test
    public void userCanCreateAccount() {
        AuthPage authPage = new AuthPage(page);

        authPage.createAccount("MahsaTestUser");

        Assert.assertTrue(page.getByTestId("nav").isVisible());
        Assert.assertTrue(page.getByTestId("view-play").isVisible());
    }

    @Test
    public void userCanLogout() {
        AuthPage authPage = new AuthPage(page);
        NavigationBar navBar = new NavigationBar(page);

        authPage.createAccount("MahsaTestUser");

        navBar.logout();

        Assert.assertTrue(
                page.getByRole(
                        AriaRole.HEADING,
                        new Page.GetByRoleOptions().setName("Welcome")
                ).isVisible()
        );
    }

    @Test
public void userCanLoginWithExistingAccount() {
    AuthPage authPage = new AuthPage(page);
    NavigationBar navBar = new NavigationBar(page);

    authPage.createAccount("MahsaTestUser");
    navBar.logout();

    authPage.login("MahsaTestUser");

    Assert.assertTrue(page.getByTestId("nav").isVisible());
    Assert.assertTrue(page.getByTestId("view-play").isVisible());
}

@Test
public void userCannotLoginWithUnknownAccount() {
    AuthPage authPage = new AuthPage(page);

    authPage.login("UnknownUser");

    Assert.assertEquals(
            authPage.getErrorMessage(),
            "No account with this name. Please register."
    );
}

@Test
public void userCannotRegisterDuplicateAccount() {
    AuthPage authPage = new AuthPage(page);
    NavigationBar navBar = new NavigationBar(page);

    authPage.createAccount("MahsaTestUser");
    navBar.logout();

    authPage.createAccount("MahsaTestUser");

    Assert.assertEquals(
            authPage.getErrorMessage(),
            "This name is already taken. Try logging in."
    );
}
}