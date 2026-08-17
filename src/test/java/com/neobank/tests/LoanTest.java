package com.neobank.tests;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.neobank.pageobjects.HomePage;
import com.neobank.pageobjects.LoanPage;
import com.neobank.pageobjects.NewAccountPage;
import com.neobank.testcomponents.BaseTest;

public class LoanTest extends BaseTest {
	
	@Parameters({"accountType"})
	@Test(groups= {"Regression"})
	public void verifyRequestLoan(String accountType) throws InterruptedException
	{
	//	String accountType="SAVINGS";
		
	
		HomePage homePage=loginPage.loginApplication("AutomationUser1", "AutomationUser1");
		homePage.isUserLoggedIn();
		NewAccountPage newAccountPage=homePage.goToNewaccount();
		newAccountPage.selectAccountTypedropDown(accountType);
		newAccountPage.createNewAccount();
		String  actualNewAccountMsg=newAccountPage.getNewAccountMsg();
		Assert.assertEquals(actualNewAccountMsg, "Account Opened!");
		String  newAccountNumber=newAccountPage.getNewAccountNumber();
		LoanPage loanPage=homePage.gotToLoan();
		loanPage.applyLoanDetails("100","10");
		loanPage.enterAccountNumber(newAccountNumber);
		loanPage.enterApplyLoan();
		String  loanRequestProcessMsg=loanPage.getLoanRequestProcessMsg();
		Assert.assertEquals(loanRequestProcessMsg, "Loan Request Processed");
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		Object[][] arr=new Object[2][3];
		arr[0][0]= "AutomationUser1";
		arr[0][1]= "AutomationUser1";
		arr[0][2]= "success";
		arr[1][0]= "InvalidUser1";
		arr[1][1]= "InvalidUser1";
		arr[1][2]= "fail";
		
		HashMap<String,String> hm=new HashMap<String,String>();
		hm.put("userName", "AutomationUser1");
		hm.put("password", "AutomationUser1");
		hm.put("expected", "sucess");
		
		HashMap<String,String> hm1=new HashMap<String,String>();
		hm1.put("userName", "InvalidUser1");
		hm1.put("password", "InvalidUser1");
		hm1.put("expected", "fail");
		
		List<HashMap<String, String>> data=getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\com\\neobank\\data\\Login.json");
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
	//	return new Object[][] {{hm},{hm1}};
	//	return new Object[][] {{"AutomationUser1","AutomationUser1","success"},{"InvalidUser1","InvalidUser1","fail"}};
	}

}
