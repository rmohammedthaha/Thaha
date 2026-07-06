package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class ExploreHotelPage extends BaseClass {
	public ExploreHotelPage() {
		PageFactory.initElements(driver, this);
		}
	
	@FindBy(xpath ="//a[contains(text(),'Welcome')]")
	private WebElement TxtMessage;
	
	@FindBy(id="state")
	private WebElement selectstate;
	
	
	@FindBy(xpath="//select[@id='city']")
	private WebElement selectcity;
	
	@FindBy(xpath = "//select[@id='room_type']")
	private WebElement selectroomtype;
	
	@FindBy(xpath = "//input[@name='check_in']")
	private WebElement checkindate;
	
	@FindBy(xpath = "//input[@name='check_out']")
	private WebElement checkoutdate;
	
	@FindBy(xpath = "//select[@id='no_rooms']")
	private WebElement noofroom;
	
	@FindBy(xpath = "//select[@id='no_adults']")
	private WebElement noofadult;
	
	@FindBy(xpath = "//input[@id='no_child']")
	private WebElement noofchild;
	
	@FindBy(xpath = "//iframe[@class='iframe']")
	private WebElement hotelframe;
	
	@FindBy(xpath = "//button[@id='searchBtn']")
	private WebElement Btnsearch;
	
	
	
	@FindBy(xpath = "//div[@id='invalid-state']")
	private WebElement Invalidstate;
	
	@FindBy(xpath = "//div[@id='invalid-city']")
	private WebElement Invalidcity;
	
	@FindBy(xpath = "//div[@id='invalid-check_in']")
	private WebElement Invalidcheckin;
	
	@FindBy(xpath = "//div[@id='invalid-check_out']")
	private WebElement Invalidcheckout;
	
	@FindBy(xpath = "//div[@id='invalid-no_rooms']")
	private WebElement Invalidnoofrooms;
	
	@FindBy(xpath = "//div[@id='invalid-no_adults']")
	private WebElement Invalidadults;
	

	

	public WebElement getInvalidstate() {
		return Invalidstate;
	}


	public WebElement getInvalidcity() {
		return Invalidcity;
	}


	public WebElement getInvalidcheckin() {
		return Invalidcheckin;
	}



	public WebElement getInvalidcheckout() {
		return Invalidcheckout;
	}

	

	public WebElement getInvalidnoofrooms() {
		return Invalidnoofrooms;
	}


	public WebElement getInvalidadults() {
		return Invalidadults;
	}


	public WebElement getTxtMessage() {
		return TxtMessage;
	}

	public String gettextwelcomemsg() {
		String loginsuccessmsg = getTextElement(TxtMessage);
		return loginsuccessmsg;
		
		}

	public WebElement getSelectstate() {
		return selectstate;
	}
	public WebElement getSelectcity() {
		return selectcity;
	}

	

	public WebElement getSelectroomtype() {
		return selectroomtype;
	}

	
	public WebElement getCheckindate() {
		return checkindate;
	}

	

	public WebElement getCheckoutdate() {
		return checkoutdate;
	}

	

	public WebElement getNoofroom() {
		return noofroom;
	}

	

	public WebElement getNoofadult() {
		return noofadult;
	}

	

	public WebElement getNoofchild() {
		return noofchild;
	}

	
	

	public WebElement getHotelframe() {
		return hotelframe;
	}

	

	public WebElement getBtnsearch() {
		return Btnsearch;
	}

	public void setBtnsearch(WebElement btnsearch) {
		Btnsearch = btnsearch;
	}
	
	
	public void SearchHotelsAllFields(String State, String City, String Roomtype, String Checkindate, String Checkoutdate, String Roomcount, String Adult, String Child)  {
	
		selectOptionByText(selectstate, State);
		selectOptionByText(selectcity, City);
		selectOptionByText(selectroomtype, Roomtype);
		sendKeysElementJS(checkindate, Checkindate);
		sendKeysElementJS(checkoutdate, Checkoutdate);
		selectOptionByText(noofroom, Roomcount);
		selectOptionByText(noofadult, Adult);
		sendKeysElementEnter(noofchild, Child);
		driver.switchTo().frame(hotelframe);
		clickElement(Btnsearch);
		driver.switchTo().defaultContent();
		}
	public void SearchHotelsSomeFields(String State, String City,  String Checkindate, String Checkoutdate,String Roomcount, String Adult) {
		selectOptionByText(selectstate, State);
		selectOptionByText(selectcity, City);
		sendKeysElementJS(checkindate, Checkindate);
		sendKeysElementJS(checkoutdate, Checkoutdate);
		selectOptionByText(noofroom, Roomcount);
		selectOptionByText(noofadult, Adult);
		driver.switchTo().frame(hotelframe);
		clickElement(Btnsearch);
		driver.switchTo().defaultContent();

	}
	 
	public void ClickSearchButton() {
		driver.switchTo().frame(hotelframe);
		clickElement(Btnsearch);
		driver.switchTo().defaultContent();

	}
	public String StateErrormsg() {
		String state = getTextElement(Invalidstate);
		return state;
}
	public String CityErrormsg() {
		String city = getTextElement(Invalidcity);
		return city;

	}
	
	public String Checkinrooms() {
    String checkin = getTextElement(Invalidcheckin);
    return checkin;
	}
	
	public String Checkoutrooms() {
		String checkout = getTextElement(Invalidcheckout);
		return checkout;

	}
	
	public String Noofrooms() {
		String Noofrooms = getTextElement(Invalidnoofrooms);
		return Noofrooms;
}
	public String Noofadults() {
		String adults = getTextElement(Invalidadults);
		return adults;
	}
	
	
	
	
	
	
	
	
	}
	

	
	
	
	


