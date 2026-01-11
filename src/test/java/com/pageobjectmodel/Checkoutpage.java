package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelements.CheckOutPageInterfaceElements;
import com.projectobjectmanager.PageObjectManager;

import Base_Class.Base;

public class Checkoutpage extends Base implements CheckOutPageInterfaceElements {
			@FindBy(xpath= cart_xpath)
			private WebElement cart;
			
			@FindBy(xpath= placeorder_xpath)
			private WebElement placeorder;
			
			@FindBy(id= Name_id) 
			private WebElement name;
			
			@FindBy(id=Country_id)
			private WebElement country;		
			@FindBy(id= City_id)
			private WebElement city;
			
			@FindBy(id=Creditcard_id)
			private WebElement creditcard;
			
			@FindBy(id= Month_id)
			private WebElement month;
			
			@FindBy(id=Year_id)
			private WebElement year;
		
			@FindBy(xpath =purchase_xpath)
			private WebElement purchase;
			
			public Checkoutpage() {
				// TODO Auto-generated constructor stub
				PageFactory.initElements(driver,this);
			}
			
		

		public void CheckoutProduct() throws IOException, InterruptedException {
			Thread.sleep(2000);
			clickElement(cart);
			explicitWait(placeorder,"visibilityof",20);
			clickElement(placeorder);
			explicitWait(name,"visibilityof",20);
			passInput(name,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
			passInput(country,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
			passInput(city,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
			passInput(creditcard,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("creditcard"));
			passInput(month,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
			passInput(year,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));
			Thread.sleep(3000);
			clickElement(purchase);	
		}
}
