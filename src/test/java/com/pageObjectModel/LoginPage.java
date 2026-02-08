package com.pageObjectModel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceElements.LoginPageInterfaceElements;
import com.pageObjectManager.PageObjectManager;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements {
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath= login_xpath) 
	private WebElement login;
	
	@FindBy(xpath= username_xpath)
	private WebElement username;
	
	@FindBy(xpath= password_xpath)
	private WebElement password;
	
	@FindBy(xpath= signin_xpath)
	private WebElement signin;
	
	@FindBy(xpath= welcometext_xpath)
	private WebElement welcometext;
	

public void validLogin() throws IOException, InterruptedException {
	click(login);
	Thread.sleep(3000);
	passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
	passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
    click(signin);
	Thread.sleep(3000);
    getText(welcometext);
	
}










}