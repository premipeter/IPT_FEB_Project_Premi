package com.runner_IPT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class DataDriver_Example {
	
public static void main(String[] args) throws InterruptedException  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
//		driver.get("https://www.facebook.com");
//		
//		String userName = ReadExcelData.getDataValue(1,0);
//		
//		driver.findElement(By.name("email")).sendKeys(userName);
//		
//		String password = ReadExcelData.getDataValue(1,1);
//		
//		driver.findElement(By.name("pass")).sendKeys(password);
//		
		
		driver.get("https://www.youtube.com/");
		Thread.sleep(3000);
		WebElement search=driver.findElement(By.xpath("//input[@name='search_query']"));
		search.click();
		String searchdata = ReadExcelData.getDataValue(4,3);
		search.sendKeys(searchdata);
		
		//driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys(search);
		
		
		
		;
		
		
	}

}
