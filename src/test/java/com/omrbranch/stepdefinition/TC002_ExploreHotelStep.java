package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.pagemanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC002_ExploreHotelStep {
	PageObjectManager pom =new PageObjectManager();
	
	

	@When("User search hotel {string}, {string}, {string}, {string}, {string}, {string}, {string} and {string}")
	public void userSearchHotelAnd(String State, String City, String Roomtype, String Checkindate, String Checkoutdate, String Roomcount, String Adult, String Child) throws InterruptedException {
	pom.getExploreHotelPage().SearchHotelsAllFields(State, City, Roomtype, Checkindate, Checkoutdate, Roomcount, Adult, Child);
	Thread.sleep(3000);
	
	
	
	}
	@Then("User should verify after search hotel success message {string}")
	public void userShouldVerifyAfterSearchHotelSuccessMessage(String Successmsg) {
	    
	}

	@When("User search hotel {string}, {string}, {string}, {string}, {string} and {string}")
	public void userSearchHotelAnd(String State, String City, String Roomtype, String Checkindate, String Checkoutdate, String Adult) throws InterruptedException {
	 pom.getExploreHotelPage().SearchHotelsSomeFields(State, City, Roomtype, Checkindate, Checkoutdate, Adult);
	 Thread.sleep(3000);
	}


	@Then("User click Search button")
	public void userClickSearchButton() {
	    pom.getExploreHotelPage().ClickSearchButton();
		
		
	}
	@Then("User should verify after search hotel error message {string}, {string}, {string}, {string}, {string} and {string}")
	public void userShouldVerifyAfterSearchHotelErrorMessageAnd(String State, String City, String Checkindate , String Checkoutdate, String Rooms, String Adult) {
	 Assert.assertEquals("verify state error msg",pom.getExploreHotelPage().StateErrormsg().contains(State));   
	 Assert.assertEquals("verify city error msg",pom.getExploreHotelPage().CityErrormsg().contains(City));
	 Assert.assertEquals("verify checkin error msg",pom.getExploreHotelPage().Checkinrooms().contains(Checkindate));
	 Assert.assertEquals("verify checkin error msg",pom.getExploreHotelPage().Checkoutrooms().contains(Checkoutdate));
	 Assert.assertEquals("verify noofrooms error msg",pom.getExploreHotelPage().Noofrooms().contains(Rooms));
	 Assert.assertEquals("verify adult error msg",pom.getExploreHotelPage().Noofadults().contains(Adult));
	}
	
	
	


	@When("User click sort from low to high")
	public void userClickSortFromLowToHigh() {
	    
	}
	@Then("User should verify after sorting that prices are listed from low to high")
	public void userShouldVerifyAfterSortingThatPricesAreListedFromLowToHigh() {
	    
	}
	

	@When("User click sort from descending order")
	public void userClickSortFromDescendingOrder() {
	    
	}
	@Then("User should verify after sorting that names are listed in descending order")
	public void userShouldVerifyAfterSortingThatNamesAreListedInDescendingOrder() {
	    
	}
	

	@When("User click Suite room type")
	public void userClickSuiteRoomType() {
	    
	}
	@Then("User should verify after filtering that Suite room type is listed")
	public void userShouldVerifyAfterFilteringThatSuiteRoomTypeIsListed() {
	    
	}
	

	@Then("User should verify the header contains {string}")
	public void userShouldVerifyTheHeaderContains(String string) {
	    
	}







	
	











}
