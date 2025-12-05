package com.orangehrmlive.demo.testsuite;

import com.orangehrmlive.demo.pages.AddUserPage;
import com.orangehrmlive.demo.pages.HomePage;
import com.orangehrmlive.demo.pages.LoginPage;
import com.orangehrmlive.demo.pages.ViewSystemUsersPage;
import com.orangehrmlive.demo.testbase.TestBase;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UsersTest extends TestBase {

    String createdUsername = "User" + System.currentTimeMillis();

    @Test (groups = {"sanity", "regression"})
    public void adminShouldAddUserSuccessfully() {

        LoginPage login = new LoginPage();
        HomePage home = new HomePage();
        ViewSystemUsersPage users = new ViewSystemUsersPage();
        AddUserPage addUser = new AddUserPage();

        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLoginButton();

        home.clickAdminTab();

        Assert.assertTrue(driver.getPageSource().contains("System Users"));

        users.clickAddButton();

        addUser.selectUserRole("Admin");
        addUser.enterEmployeeName("Ananya Dash");
        addUser.enterUsername(createdUsername);
        addUser.selectStatus("Disabled");
        addUser.enterPassword("Pass1234!");
        addUser.enterConfirmPassword("Pass1234!");
        addUser.clickSave();

        Assert.assertTrue(driver.getPageSource().contains("Successfully Saved"));
    }

    @DataProvider(name = "userData")
    public Object[][] getUserData() {
        return new Object[][]{
                {"Admin", "Admin", "Paul Collings", "Enable"},
                {"Cassidy.Hope", "ESS", "Cassidy Hope", "Enable"},
                {"Nina.Patel", "ESS", "Nina Patel", "Enable"},
                {"Odis.Adalwin", "Admin", "Odis Adalwin", "Enable"}
        };

    }


    @Test(groups = {"smoke", "regression"})

    public void searchTheUserAndVerifyTheMessageRecordFound(String userName, String userRole,
                                                            String employeeName, String status) {

        LoginPage login = new LoginPage();
        HomePage home = new HomePage();
        ViewSystemUsersPage users = new ViewSystemUsersPage();

        // 1. Login
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLoginButton();

        // 2. Click Admin
        home.clickAdminTab();

        // 3–6. Fill search form
        users.enterUsername(userName);
        users.selectUserRole(userRole);
        users.enterEmployeeName(employeeName);
        users.selectStatus(status);

        // 7. Click Search
        users.clickSearchButton();

        // 8. Verify message
        String pageSource = driver.getPageSource();
        Assert.assertEquals(pageSource.contains("(1) Record Found"), "Record not found!");

        // 9. Verify username appears in results
        Assert.assertEquals(users.verifyUserInSearchResult(userName), userName + " not found!");

        // 10. Click Reset
        users.clickResetButton();
    }
}
