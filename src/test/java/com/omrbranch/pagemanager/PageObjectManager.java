package com.omrbranch.pagemanager;

import com.omrbranch.pages.BookHotelPage;
import com.omrbranch.pages.BookingConfirmationPage;
import com.omrbranch.pages.ExploreHotelPage;
import com.omrbranch.pages.LoginPage;
import com.omrbranch.pages.MyBookingPage;
import com.omrbranch.pages.SelectHotelPage;

public class PageObjectManager {
	
	private LoginPage loginPage;
	private ExploreHotelPage exploreHotelPage;

	private BookHotelPage bookhotelpage;
	private BookingConfirmationPage bookingconfirmation;
	private SelectHotelPage selecthotel;
	private MyBookingPage mybooking;


	public LoginPage getLoginPage() {
		return (loginPage == null) ? loginPage = new LoginPage() : loginPage;
	}

	public ExploreHotelPage getExploreHotelPage() {
		return (exploreHotelPage == null) ? exploreHotelPage = new ExploreHotelPage() : exploreHotelPage;
	}

	public BookHotelPage getBookhotelpage() {
		return (bookhotelpage==null)? bookhotelpage =new BookHotelPage() : bookhotelpage;
	}

	

	public BookingConfirmationPage getBookingconfirmation() {
		return (bookingconfirmation==null)? bookingconfirmation= new BookingConfirmationPage() :bookingconfirmation;
	}

	
	

	public SelectHotelPage getSelecthotel() {
		return (selecthotel==null) ? selecthotel =new SelectHotelPage() : selecthotel;
	}

	

	public MyBookingPage getMybooking() {
		return (mybooking==null) ? mybooking =new MyBookingPage() : mybooking;
	}

	
	
	
	

}

