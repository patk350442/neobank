package com.neobank.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {
	WebDriver driver;
	public RegistrationPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	@FindBy(xpath="//a[text()='Register']")
	WebElement register;
	
	@FindBy(name="customer.firstName")
	WebElement customerFirstName;
	
	@FindBy(name="customer.lastName")
	WebElement customerLastName;
	
	@FindBy(name="customer.address.street")
	WebElement customerAddressStreet;
	
	@FindBy(name="customer.address.city")
	WebElement customerAddressCity;
	
	@FindBy(name="customer.address.state")
	WebElement customerAddressState;
	
	@FindBy(name="customer.address.zipCode")
	WebElement customerAddressZipCode;
	
	@FindBy(name="customer.phoneNumber")
	WebElement customerPhoneNumber;
	
	@FindBy(name="customer.ssn")
	WebElement customerSsn;
	
	@FindBy(name="customer.username")
	WebElement customerUsername;
	
	@FindBy(name="customer.password")
	WebElement customerPassword;
	
	@FindBy(name="repeatedPassword")
	WebElement repeatedPassword;
	
	@FindBy(css="input[value='Register']")
	WebElement registerButton;
	
	@FindBy(css="span.error")
	WebElement duplicateUserRegistrationErrorMsg;
	
	public void enterFirstName(String firstName)
	{
		customerFirstName.sendKeys(firstName);
	}
	
	public void enterLastName(String lastName)
	{
		customerLastName.sendKeys(lastName);
	}
	
	public void enterAddressStreet(String AddressStreet)
	{
		customerAddressStreet.sendKeys(AddressStreet);
	}
	
	public void enterAddressCity(String AddressCity)
	{
		customerAddressCity.sendKeys(AddressCity);
	}
	
	public void enterState(String state) {
        customerAddressState.sendKeys(state);
    }

    public void enterZipCode(String zipCode) {
        customerAddressZipCode.sendKeys(zipCode);
    }

    public void enterPhoneNumber(String phoneNumber) {
        customerPhoneNumber.sendKeys(phoneNumber);
    }

    public void enterSsn(String ssn) {
        customerSsn.sendKeys(ssn);
    }

    public void enterUsername(String username) {
        customerUsername.sendKeys(username);
    }

    public void enterPassword(String password) {
        customerPassword.sendKeys(password);
    }
    
    public void enterRepeatedPassword(String repeatedPasswordText)
    {
        repeatedPassword.sendKeys(repeatedPasswordText);
    }
    
    public HomePage clickRegistrationButton()
    {
    	registerButton.click();
    	return new HomePage(driver);
    }
    
    
    public String getDuplicateUserRegistrationErrorMsg()
    {
    	return 	duplicateUserRegistrationErrorMsg.getText();
    }

    
    
}
