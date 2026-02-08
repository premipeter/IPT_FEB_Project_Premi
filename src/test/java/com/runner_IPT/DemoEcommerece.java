package com.runner_IPT;

import java.io.IOException;

import com.base.Base_Class;
import com.pageObjectManager.PageObjectManager;
import com.utility.FileReaderManager;

public class DemoEcommerece extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {

		
		  launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		  launchURL(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
		  PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		  PageObjectManager.getPageObjectManager().getProductPage().productSelect();
		  PageObjectManager.getPageObjectManager().getCartPage().cartPage();
		  
		 

	}

}
