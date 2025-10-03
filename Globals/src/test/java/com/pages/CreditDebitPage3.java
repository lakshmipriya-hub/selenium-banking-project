package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreditDebitPage3 extends CreditDebitPage2{
	
	public CreditDebitPage3() {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//button[normalize-space()='Deposit']")
	private WebElement depBtn;

	@FindBy(xpath="//input[@placeholder='amount']")
	private WebElement amount;

	@FindBy(xpath="//button[normalize-space()='Withdrawl']")
	private WebElement wdBtn;
	

	@FindBy(xpath="//button[@type='submit']")
	private WebElement submit;
	
	@FindBy(xpath="(//strong[@class='ng-binding'])[2]")
	private WebElement balance;

	public WebElement getDepBtn() {
		return depBtn;
	}


	public WebElement getAmount() {
		return amount;
	}


	public WebElement getWdBtn() {
		return wdBtn;
	}


	public WebElement getSubmit() {
		return submit;
	}


	public WebElement getBalance() {
		return balance;
	}


	
	
	
	
	
	
	
}
