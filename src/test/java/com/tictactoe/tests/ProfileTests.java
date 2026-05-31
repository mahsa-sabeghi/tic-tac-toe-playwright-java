package com.tictactoe.tests;

import com.tictactoe.base.BaseTest;
import com.tictactoe.pages.AuthPage;
import com.tictactoe.pages.NavigationBar;
import com.tictactoe.pages.ProfilePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProfileTests extends BaseTest {

    @Test
    public void userCanUpdateProfileName() {
        AuthPage authPage = new AuthPage(page);
        NavigationBar nav = new NavigationBar(page);
        ProfilePage profile = new ProfilePage(page);

        authPage.createAccount("MahsaTestUser");
        nav.goToProfile();
        profile.updateName("MahsaUpdated");

        Assert.assertEquals(page.getByTestId("input-profile-name").inputValue(), "MahsaUpdated");
    }
    @Test
public void userCanDeleteAccount() {
    AuthPage authPage = new AuthPage(page);
    NavigationBar navBar = new NavigationBar(page);
    ProfilePage profilePage = new ProfilePage(page);

    authPage.createAccount("MahsaTestUser");

    navBar.goToProfile();
    profilePage.deleteAccount();

    Assert.assertTrue(page.getByTestId("input-name").isVisible());
}
}