package com.execution;

import org.junit.Test;
import org.openqa.selenium.WebElement;
import com.pages.Login;
import com.pages.Page2;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RunScript extends Login{
			
	

	@Test
	public void a1() throws InterruptedException {
		
		initializeDriver("chrome");
		
		openUrl("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
		
		Login l = new Login();
		
		WebElement clickButton = l.getbankManagerButton();
		
		clickButton.click();
	
		
	}
	
	

	

	@Test
	public void a2() throws InterruptedException, IOException {
	    
		Page2 p = new Page2();
	    
		// data interpretation
	    FileInputStream file = new FileInputStream(new File("C:\\Users\\AIONE COMPUTER\\eclipse-workspace\\Globals\\Data\\CustomerData.xlsx"));
	    Workbook workbook = new XSSFWorkbook(file);
	    Sheet sheet = workbook.getSheetAt(0);
	    List<String[]> excelData = new ArrayList<>();

	    
	    for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	        Row row = sheet.getRow(i);
	        String[] rowData = new String[3];
	        rowData[0] = row.getCell(0).getStringCellValue(); 
	        rowData[1] = row.getCell(1).getStringCellValue(); 
	        rowData[2] = row.getCell(2).getStringCellValue(); 
	        excelData.add(rowData);
	    }

	    // data update
	    for (String[] data : excelData) {
	        WebElement customerButton = p.getAddCustomerButton();
	        customerButton.click();
	        
	        WebElement fN = p.getFirstNameField();
	        fN.sendKeys(data[0]);
	        
	        WebElement lN = p.getLastNameField();
	        lN.sendKeys(data[1]);
	        
	        WebElement postCode = p.getPostCodeField();
	        postCode.sendKeys(data[2]);
	        
	        WebElement submit = p.getSubmitButton();
	        submit.click();
	        
	        Thread.sleep(1000); 
	        acceptAlert();
	        Thread.sleep(1000); 
	        
	    }

	    // view customers data in customers section
	    
	    WebElement customersButton = p.getCustomersButton();
	    customersButton.click();
	    Thread.sleep(1000); 
	    takeScreenshot("C:\\Users\\AIONE COMPUTER\\eclipse-workspace\\Globals\\ScreenshotArtefacts\\AllCustomers.png");
	    
	    // verify data existence
	    WebElement table = p.getTableData(); 
	    List<WebElement> rows = table.findElements(By.tagName("tr"));
	    
	    for (int i = 1; i < rows.size(); i++) { 
	        WebElement row = rows.get(i);
	        List<WebElement> cells = row.findElements(By.tagName("td"));
	        
	        if (cells.size() >= 4) { 
	            String firstName = cells.get(0).getText().trim();
	            String lastName = cells.get(1).getText().trim();
	            String postCode = cells.get(2).getText().trim();
	            
	            
	            boolean found = false;
	            for (String[] excelRow : excelData) {
	                if (excelRow[0].equals(firstName) && excelRow[1].equals(lastName) && excelRow[2].equals(postCode)) {
	                    found = true;
	                    System.out.println("data order " + firstName + " " + lastName + " " + postCode);
	                    break;
	                }
	            }
	            if (!found) {
	                System.out.println("data in-order: " + firstName + " " + lastName + " " + postCode);
	            }
	        }
	    }

	    
	    file.close();
	    
	    // locating data for removal operation    
	    String[][] rowsToDelete = {
	        {"Jackson", "Frank", "L789C349"},
	        {"Christopher", "Connely", "L789C349"}
	    };
	    
	    // iterating across table for delete
	    for (String[] data : rowsToDelete) {
	        String firstName = data[0];
	        String lastName = data[1];
	        String postCode = data[2];
	        
	        for (int i = 1; i < rows.size(); i++) { 
	            WebElement row = rows.get(i);
	            List<WebElement> cells = row.findElements(By.tagName("td"));
	            
	            if (cells.size() >= 4) {
	                String rowFirstName = cells.get(0).getText().trim();
	                String rowLastName = cells.get(1).getText().trim();
	                String rowPostCode = cells.get(2).getText().trim();
	                
	                if (rowFirstName.equals(firstName) && rowLastName.equals(lastName) && rowPostCode.equals(postCode)) {
	                    
	                    String deleteXPath = "//tbody/tr[" + (i + 1) + "]/td[5]/button[1]";
	                    WebElement deleteButton = driver.findElement(By.xpath(deleteXPath));
	                    deleteButton.click();
	                    System.out.println("Data Deleted "+rowFirstName+" "+rowLastName+" "+rowPostCode);
	                    Thread.sleep(1000);
	                    break; 
	                }
	            }
	        }
	    }
	    
	    takeScreenshot("C:\\Users\\AIONE COMPUTER\\eclipse-workspace\\Globals\\ScreenshotArtefacts\\UpdatedCustomers.png");
	    
	    Thread.sleep(1000);
	    
	    closeBrowser();
	}
	
	
	
}
