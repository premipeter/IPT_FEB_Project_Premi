package com.interfaceElements;

public interface CartPageInterfaceElements {
	
	String cart_xpath = "//a[text()='Cart']";
	String cartProductAdded_xpath= "//td[text()='Sony vaio i5']";
	String placeOrder_xpath = "//button[text()='Place Order']";
	String placeOrderName_xpath = "//input[@id='name']";
	String placeOrderCountry_xpath = "//input[@id='country']";
	String placeOrderCity_xpath = "//input[@id='city']";
	String placeOrderCard_xpath = "//input[@id='card']";
	String placeOrderMonth_xpath = "//input[@id='month']";
	String placeOrderYear_xpath = "//input[@id='year']";
	String purchaseButton_xpath = "//button[@onclick='purchaseOrder()']";
	String orderPurchasedMessage_xpath= "//h2[text()='Thank you for your purchase!']";
	
	
	
	
	
	
	
	

}
