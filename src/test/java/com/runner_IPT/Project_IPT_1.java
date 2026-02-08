package com.runner_IPT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;

public class Project_IPT_1 extends Base_Class {
	
	public static void main(String[] args) throws InterruptedException {
		
		launchBrowser("chrome");
		launchURL("https://www.amazon.in/");
		getTitle();
		getCurrentURL();
		WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
		click(search);
	    passInput(search, "mobile"); 
	    navigate("refresh");
		navigateTo("https://www.flipkart.com/"); 
		navigate("back");
		navigate("forward"); 
		WebElement mobile=driver.findElement(By.xpath("//a[text()='Mobiles']"));
		getText(mobile);
		actions(mobile, "movetoelement");
		actions(mobile, "rightclick");
		actionsDragAndDrop(search, mobile);
		windowHandle();
		click(search);
		browserClose();
		browserTerminate();
		
	}
	
	

}
