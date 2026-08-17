package com.neobank.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.Driver;
import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;

import com.neobank.pageobjects.HomePage;
import com.neobank.pageobjects.LoginPage;
import com.neobank.pageobjects.RegistrationPage;
import com.neobank.testcomponents.BaseTest;

public class RegistrationTest extends BaseTest{
	
	//add this method in baseTest
   
    
	String userName = getRandomString();
    
	@Test(groups= {"Regression","Sanity"})
	public void verifyUserRegistration() throws InterruptedException
	{	
		String uniquePassword = getRandomString();
		
		
		RegistrationPage registrationPage = loginPage.clickregistrationLink();
		registrationPage.enterFirstName(getRandomString());
		registrationPage.enterLastName(getRandomString());
		registrationPage.enterAddressStreet(getRandomString());
		registrationPage.enterAddressCity(getRandomString());
		registrationPage.enterState(getRandomString());
		registrationPage.enterZipCode(getRandomString());
		registrationPage.enterPhoneNumber(getRandomString());
		registrationPage.enterSsn(getRandomString());
		registrationPage.enterUsername(userName);
		registrationPage.enterPassword(uniquePassword);
		registrationPage.enterRepeatedPassword(uniquePassword);
		HomePage homePage=registrationPage.clickRegistrationButton();
		String	actualMsg=homePage.getConfirmationMsg();
		Assert.assertEquals(actualMsg, "Your account was created successfully. You are now logged in.");
		Assert.assertTrue(homePage.validateUser(userName));
	}
	
	@Test(dependsOnMethods= {"verifyUserRegistration"},groups= {"Sanity"})
	public void verifyDuplicateUserRegistration()
	{

		String uniquePassword = getRandomString();
		
		
		RegistrationPage registrationPage = loginPage.clickregistrationLink();
		registrationPage.enterFirstName(getRandomString());
		registrationPage.enterLastName(getRandomString());
		registrationPage.enterAddressStreet(getRandomString());
		registrationPage.enterAddressCity(getRandomString());
		registrationPage.enterState(getRandomString());
		registrationPage.enterZipCode(getRandomString());
		registrationPage.enterPhoneNumber(getRandomString());
		registrationPage.enterSsn(getRandomString());
		registrationPage.enterUsername(userName);
		registrationPage.enterPassword(uniquePassword);
		registrationPage.enterRepeatedPassword(uniquePassword);
		registrationPage.clickRegistrationButton();
		String actualErrorMsg=registrationPage.getDuplicateUserRegistrationErrorMsg();
		Assert.assertEquals(actualErrorMsg, "This username already exists.");
	}
	
	

}
