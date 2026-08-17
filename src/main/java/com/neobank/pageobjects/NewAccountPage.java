package com.neobank.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neobank.abstractcomponents.AbstractComponent;

public class NewAccountPage extends AbstractComponent {

	WebDriver driver;

	public NewAccountPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "select[id='type']")
	WebElement dropDown;
	
	@FindBy(css = "input[value='Open New Account']")
	WebElement openNewAccountButton;

	@FindBy(css = "div#openAccountResult h1")
	WebElement openNewAccountResult;

	@FindBy(css = "a#newAccountId")
	WebElement accountNumber;
	
	
	

	By openNewAccountMsg = By.cssSelector("div#openAccountResult h1");
	By openNewAccountButtonBy = By.cssSelector("input[value='Open New Account']");

	public void selectAccountTypedropDown(String accountType) {
		selectDropDown(dropDown, accountType);
	}
	
	

	public void createNewAccount() throws InterruptedException {
		waitForElementToBeClickable(openNewAccountButton);
		 Thread.sleep(500);
		openNewAccountButton.click();
		
		//jsExecutor(openNewAccountButton);
	}

	public String getNewAccountMsg() {
		waitForElementToAppear(openNewAccountMsg);
		return openNewAccountResult.getText();
	}

	public String getNewAccountNumber() {
		return accountNumber.getText();
	}

}
