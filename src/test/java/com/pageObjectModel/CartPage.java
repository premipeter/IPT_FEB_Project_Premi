package com.pageObjectModel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceElements.CartPageInterfaceElements;
import com.pageObjectManager.PageObjectManager;

public class CartPage extends Base_Class implements CartPageInterfaceElements{
	
	public CartPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath= cart_xpath)
	private WebElement cartButton;
	
	@FindBy(xpath= cartProductAdded_xpath)
	private WebElement cartProduct;
	
	@FindBy(xpath= placeOrder_xpath)
	private WebElement placeOrderButton;
	
	@FindBy(xpath= placeOrderName_xpath)
	private WebElement nameTxtBox;
	
	@FindBy(xpath= placeOrderCountry_xpath)
	private WebElement countryTxtBox;
	
	@FindBy(xpath= placeOrderCity_xpath)
	private WebElement cityTxtBox;
	
	@FindBy(xpath= placeOrderCard_xpath)
	private WebElement cardTxtBox;
	
	@FindBy(xpath= placeOrderMonth_xpath)
	private WebElement monthTxtBox;
	
	@FindBy(xpath= placeOrderYear_xpath)
	private WebElement yearTxtBox;
	
	@FindBy(xpath= purchaseButton_xpath)
	private WebElement purchaseButton;
	
	@FindBy(xpath= orderPurchasedMessage_xpath)
	private WebElement purchasedMessage;
	
	public void cartPage() throws IOException, InterruptedException { 
		
		click(cartButton);
		Thread.sleep(3000);
		getText(cartProduct);
		click(placeOrderButton);
		Thread.sleep(3000);
		passInput(nameTxtBox, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
		passInput(countryTxtBox, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
		passInput(cityTxtBox, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
		passInput(cardTxtBox, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("card"));
		passInput(monthTxtBox, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
		passInput(yearTxtBox, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));
		Thread.sleep(1000);
		click(purchaseButton);
		Thread.sleep(1000);
        click(purchasedMessage);
		
		
	
	
	}
	}
	
	
	

