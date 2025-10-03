package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page2 extends Login{
		
	public Page2() {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	

	@FindBy(xpath="//button[normalize-space()='Add Customer']")
	private WebElement addCustomerButton;
	
	
	@FindBy(xpath="//input[@placeholder='First Name']")
	private WebElement firstNameField;
	
	@FindBy(xpath="//input[@placeholder='Last Name']")
	private WebElement lastNameField;
	
	@FindBy(xpath="//input[@placeholder='Post Code']")
	private WebElement postCodeField;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement submitButton;

	@FindBy(xpath="//button[normalize-space()='Customers']")
	private WebElement customersButton;
	
	
	@FindBy(xpath="//table[@class='table table-bordered table-striped']")
	private WebElement tableData;
	
	public WebElement getAddCustomerButton() {
		return addCustomerButton;
	}


	public WebElement getFirstNameField() {
		return firstNameField;
	}


	public WebElement getLastNameField() {
		return lastNameField;
	}


	public WebElement getPostCodeField() {
		return postCodeField;
	}


	public WebElement getSubmitButton() {
		return submitButton;
	}


	public WebElement getCustomersButton() {
		return customersButton;
	}


	public WebElement getTableData() {
		return tableData;
	}

	
	
	
	
	
}
