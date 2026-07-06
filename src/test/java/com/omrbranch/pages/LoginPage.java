package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class LoginPage extends BaseClass{
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(id="email")
	private WebElement Txtemail;
	
	@FindBy(id="pass")
	private WebElement Txtpassword;
	
	@FindBy(xpath="//button[text()='Login']")
	private WebElement BtnLogin;
	
	@FindBy(id="errorMessage")
	private WebElement textLoginErrorMessage;
		
		public WebElement getTxtemail() {
		return Txtemail;
	}

	public WebElement getTxtpassword() {
		return Txtpassword;
	}

	public WebElement getBtnLogin() {
		return BtnLogin;
	}

	public WebElement getTextLoginErrorMessage() {
		return textLoginErrorMessage;
		
	}
	public void Login(String emailId,String password) {
		sendKeysElement(Txtemail, emailId);
		sendKeysElement(Txtpassword, password);
		clickElement(BtnLogin);
	}
	public void LoginEnterKey(String emailId,String password) {
		sendKeysElement(Txtemail, emailId);
		sendKeysElementEnter(Txtpassword, password);
	}
		public String getLoginErrorMsgText() {
			String text = getTextElement(textLoginErrorMessage);
			return text;
		}
}
