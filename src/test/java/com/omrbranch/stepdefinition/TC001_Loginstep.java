package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.pagemanager.PageObjectManager;

import io.cucumber.java.en.*;

public class TC001_Loginstep {
	PageObjectManager pom= new PageObjectManager();
	

	@Given("User is on the OMR Branch hotel page")
	public void userIsOnTheOMRBranchHotelPage() {
	    
	}
	@When("User enters {string} and {string}")
	public void userEntersAnd(String emailId, String password) {
		pom.getLoginPage().Login(emailId, password);
	    
	}
	@Then("User should verify success message after login {string}")
	public void userShouldVerifySuccessMessageAfterLogin(String loginsuccessmsg) {
		String actualmsg = pom.getExploreHotelPage().gettextwelcomemsg();
		Assert.assertEquals("verify msg", loginsuccessmsg,actualmsg);
	}
	
	
	@When("User enters {string} and {string} with enter key")
	public void userEntersAndWithEnterKey(String emailId, String password) {
		pom.getLoginPage().LoginEnterKey(emailId, password);
	    
	}
	
	

	@Then("User should verify error message after login {string}")
	public void userShouldVerifyErrorMessageAfterLogin(String text) {
		String loginErrorMsgText = pom.getLoginPage().getLoginErrorMsgText();
		boolean contains = loginErrorMsgText.contains(text);
		Assert.assertTrue(loginErrorMsgText, contains);
	    
	}









	
		
	

}
