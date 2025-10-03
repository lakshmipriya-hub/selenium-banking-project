package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseRun;

public class CreditDebitPage1 extends BaseRun{
	
	public CreditDebitPage1() {
		
		PageFactory.initElements(driver, this);
			
	}
	
	

	@FindBy(xpath="//button[normalize-space()='Customer Login']")
	private WebElement customerButton;



	public WebElement getCustomerButton() {
		return customerButton;
	}
	
	
	
	

}
