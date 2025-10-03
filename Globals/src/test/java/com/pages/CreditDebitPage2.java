package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreditDebitPage2 extends CreditDebitPage1{
	

	public CreditDebitPage2() {
		
		PageFactory.initElements(driver, this);
			
	}
	
	

	@FindBy(id="userSelect")
	private WebElement customerDDLButton;

	@FindBy(xpath="//option[text()='Hermoine Granger']")
	private WebElement selectCustomer;

	@FindBy(xpath="//button[normalize-space()='Login']")
	private WebElement clickLogin;

	
	
	
	
	public WebElement getCustomerDDLButton() {
		return customerDDLButton;
	}

	public WebElement getSelectCustomer() {
		return selectCustomer;
	}

	public WebElement getClickLogin() {
		return clickLogin;
	}


	
	
	
}
