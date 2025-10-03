package com.execution;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.base.BaseRun;
import com.pages.CreditDebitPage1;
import com.pages.CreditDebitPage2;
import com.pages.CreditDebitPage3;
import com.pages.Login;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

public class RunCreditDebit extends BaseRun{
		
	
	
	@Test
	public void a1() throws InterruptedException {
		
		initializeDriver("chrome");
		
		openUrl("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
		
		CreditDebitPage1 c = new CreditDebitPage1();
		
		WebElement customerButton = c.getCustomerButton();
		
		customerButton.click();
			
	}
	
	@Test
	public void a2() throws InterruptedException{
		
		
		CreditDebitPage2 c2 = new CreditDebitPage2();
		
		
		WebElement customerDDLButton = c2.getCustomerDDLButton();
		
		customerDDLButton.click();
		
		
		    
	    Select dropdown = new Select(customerDDLButton);
	    
	    // Select "Hermione Granger" by visible text
	    dropdown.selectByIndex(1);
	    	    
	    Thread.sleep(1000); // Optional wait for UI update
		
	    
	    WebElement clickLogin = c2.getClickLogin();
		
		clickLogin.click();
		
		
		Thread.sleep(1000);
		
			
	}
	


	@Test
	public void a3() throws InterruptedException, IOException {
	    
		
		CreditDebitPage3 c3 = new CreditDebitPage3();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    
	    FileInputStream file = new FileInputStream(new File("C:\\Users\\AIONE COMPUTER\\eclipse-workspace\\Globals\\Data\\CustomerData.xlsx"));
	    Workbook workbook = new XSSFWorkbook(file);
	    Sheet sheet = workbook.getSheetAt(1);
	    int initialRow = 1; 

	    
	    

	    // Iterate through Excel rows
	    for (int i = initialRow; i <= sheet.getLastRowNum(); i++) {
	        Row row = sheet.getRow(i);
	        if (row != null) {
	            double amount = row.getCell(0).getNumericCellValue(); // Amount in column A
	            String transactionType = row.getCell(1).getStringCellValue().trim(); // Transaction Type in column B

	            // Perform transaction based on type
	            if ("Credit".equalsIgnoreCase(transactionType)) {
	                c3.getDepBtn().click();
	                wait.until(ExpectedConditions.visibilityOf(c3.getAmount()));
	                c3.getAmount().sendKeys(String.valueOf(amount));
	                c3.getSubmit().click();
	                Thread.sleep(2000);
	            } else if ("Debit".equalsIgnoreCase(transactionType)) {
	                c3.getWdBtn().click();
	                wait.until(ExpectedConditions.visibilityOf(c3.getAmount()));
	                c3.getAmount().sendKeys(String.valueOf(amount));
	                c3.getSubmit().click();
	                Thread.sleep(2000);
	            }

	            
	            String uiBalanceText = c3.getBalance().getText().trim();
	            System.out.println(uiBalanceText);
	            
	            
	            Cell balanceCell = row.createCell(2); // Column C (index 2)
	            balanceCell.setCellValue(uiBalanceText);
	            
	            Thread.sleep(1000); // Optional small delay between transactions
	        }
	    }

	    
	    FileOutputStream outputStream = new FileOutputStream("C:\\Users\\AIONE COMPUTER\\eclipse-workspace\\Globals\\Data\\CustomerData.xlsx");
	    workbook.write(outputStream);
	    outputStream.close();
	    file.close();
	    
	    
	    
	    System.out.println("Transaction Completed, Amount Updated in Customer Data Workbook");
	    
	    closeBrowser();
	    
	}
	
	
	
}
