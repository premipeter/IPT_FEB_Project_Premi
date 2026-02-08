package com.pageObjectManager;

import com.pageObjectModel.CartPage;
import com.pageObjectModel.LoginPage;
import com.pageObjectModel.ProductPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private static PageObjectManager pageObjectManager;
	private FileReaderManager fileReader;
	private LoginPage loginPage;
	private ProductPage productPage;
	private CartPage cartPage;
	
	
	public static PageObjectManager getPageObjectManager() {
		if(pageObjectManager== null) {
			pageObjectManager= new PageObjectManager();
		}
		return pageObjectManager;
	}
	public FileReaderManager getFileReader() {
		if(fileReader == null) {
			fileReader=new FileReaderManager();
		}
		return fileReader;
	}
	public LoginPage getLoginPage() {
		if(loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}
	public ProductPage getProductPage() {
		if(productPage == null) {
			productPage = new ProductPage();
		}
		return productPage;
	}
	
	public CartPage getCartPage() {
		if(cartPage == null) {
			cartPage =new CartPage();
		}
		return cartPage;
	}
	
	
	
	
	
	
	
	
	

}
