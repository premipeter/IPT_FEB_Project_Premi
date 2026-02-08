package com.pageObjectModel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceElements.ProductPageInterfaceElements;

public class ProductPage extends Base_Class implements ProductPageInterfaceElements {
	
	public ProductPage() {
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(xpath= laptop_xpath)
	private WebElement laptop;
	
	@FindBy(xpath= sonylapProduct_xpath)
	private WebElement laptopOption;
	
	@FindBy(xpath= addcart_xpath)
	private WebElement addCart;
	
	public void productSelect() throws IOException, InterruptedException {
		click(laptop);
		Thread.sleep(1000);
		click(laptopOption);
		Thread.sleep(3000);
		click(addCart);
		Thread.sleep(1000);
		alertAcceptDismiss("accept");
		
	}
	
	
	
	
}


