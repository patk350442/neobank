package com.neobank.tests;

import java.io.IOException;
import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.neobank.pageobjects.HomePage;
import com.neobank.testcomponents.BaseTest;
import com.neobank.testcomponents.Retry;

public class LoginTest extends BaseTest {

//	AutomationUser1

	// add dataProvider to this test
	@Test(dataProvider = "getData", dataProviderClass = LoanTest.class, groups = { "Sanity" },retryAnalyzer=Retry.class)
//	public void verifyLogin(String userName,String password, String expected) throws InterruptedException, IOException {
	public void verifyLogin(HashMap<String, String> map) throws InterruptedException, IOException {
		String userName = map.get("userName");
		String password = map.get("password");
		String expected = map.get("expected");

		// we can also use prop.getProperty("user") for user and password

		HomePage homePage = loginPage.loginApplication(userName, password);

		boolean loginStatus = homePage.isUserLoggedIn();
		System.out.println(loginStatus);
		if (expected.equalsIgnoreCase("success")) 
		{
			if (loginStatus == true)
			{
				Assert.assertTrue(true);
				homePage.clickLogout();
			}
			else
			{
				Assert.assertTrue(false);
			}
		}

		if (expected.equalsIgnoreCase("fail")) 
		{
			if (loginStatus == false) 
			{
				Assert.assertEquals(loginPage.getLoginErrorMsg(),"The username and password could not be verified.");
			}
			else
			{
				Assert.assertTrue(false);
				homePage.clickLogout();

			}
		}

	}
}
