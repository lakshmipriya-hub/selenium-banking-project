package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseRun;

public class Login extends BaseRun{
				
	public Login() {
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(xpath="//button[normalize-space()='Bank Manager Login']")
	private WebElement bankManagerButton;


	public WebElement getbankManagerButton() {
		return bankManagerButton;
	}
	


	
}
