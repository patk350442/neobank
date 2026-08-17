package com.neobank.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neobank.abstractcomponents.AbstractComponent;

public class LoanPage extends AbstractComponent{

	WebDriver driver;
	public LoanPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="amount")
	WebElement loanAmount;
	
	@FindBy(id="downPayment")
	WebElement loanDownPayment;
	
	@FindBy(xpath="//input[@type='button' and @class='button']")
	WebElement applyLoanButton;
	
	
	@FindBy(css="select#fromAccountId")
	WebElement fromAccountDropDown;
	
	@FindBy(css="div#requestLoanResult h1")
	WebElement loanRequestProcessMsg;
	
	
	
	By loanAmountBy=By.id("amount");
	By loanRequestProcessMsgBy=By.cssSelector("div#requestLoanResult h1");
	
	
	public void applyLoanDetails(String loanAmt, String downPaymentAmt)
	{
		waitForElementToAppear(loanAmountBy);
		loanAmount.sendKeys(loanAmt);
		loanDownPayment.sendKeys(downPaymentAmt);
		
	}
	
	public void enterAccountNumber(String accountNumber)
	{
		selectDropDown(fromAccountDropDown, accountNumber);
	}
	
	public void enterApplyLoan()
	{
		applyLoanButton.click();
	}
	
	public String getLoanRequestProcessMsg()
	{
		waitForElementToAppear(loanRequestProcessMsgBy);
		return loanRequestProcessMsg.getText();
	}
}
