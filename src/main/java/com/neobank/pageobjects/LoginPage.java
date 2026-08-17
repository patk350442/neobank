package com.neobank.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[text()='Register']")
	WebElement register;
	
	@FindBy(css="input[name='username']")
	WebElement loginUsername;
	
	@FindBy(css="input[name='password']")
	WebElement loginPassword;
	
	@FindBy(css="input[value='Log In']")
	WebElement loginButton;
	
	@FindBy(css="p.error")
	WebElement loginErrorMsg;
	
	public RegistrationPage clickregistrationLink()
	{
		register.click();
		return new RegistrationPage(driver);
	}

	public HomePage loginApplication(String userName, String password)
	{
		loginUsername.sendKeys(userName);
		loginPassword.sendKeys(password);
		loginButton.click();
		return new HomePage(driver);
	}
	
	public String getLoginErrorMsg()
	{
		return loginErrorMsg.getText();
	}
	
	public void goTo()
	{
	driver.get("https://parabank.parasoft.com/");
		
	}

	
	
	
	
	
	
}
