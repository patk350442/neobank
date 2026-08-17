package com.neobank.pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.neobank.abstractcomponents.AbstractComponent;

public class HomePage extends AbstractComponent {
	
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="div#rightPanel p")
	WebElement msgConfirmation;
	
	@FindBy(css="div#rightPanel h1")
	WebElement welcomeUser;
	
	@FindBy(css="p.smallText")
	WebElement welcomeText;
	
	@FindBy(xpath="//a[text()='Log Out']")
	WebElement logoutButton;
	
	@FindBy(xpath="//a[text()='Open New Account']")
	WebElement newAccountOption;
	
	@FindBy(xpath="//a[text()='Request Loan']")
	WebElement requestLoanOption;
	
	By welcomeTextBy=By.cssSelector("p.smallText");
	By msgConfirmationBy=By.cssSelector("div#rightPanel p");
	
	public String getConfirmationMsg()
	{
		waitForElementToAppear(msgConfirmationBy);
		return msgConfirmation.getText();
	}
	
	public boolean validateUser(String firstName)
	{
		 return  firstName.equalsIgnoreCase(welcomeUser.getText().split(" ")[1]);
	}
	
	public boolean isUserLoggedIn()
	{
		try
		{
			waitForElementToAppear(welcomeTextBy);
			return welcomeText.isDisplayed();
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public LoginPage clickLogout()
	{
		logoutButton.click();
		return new LoginPage(driver);
	}
	
	
	public NewAccountPage goToNewaccount()
	{
		newAccountOption.click();
		return new NewAccountPage(driver);
	}
	
	public LoanPage gotToLoan()
	{
		requestLoanOption.click();
		return new LoanPage(driver);
		
	}

}
