package com.pageobjectmodel;

import org.openqa.selenium.Alert;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelements.SearchPageInterfaceElements;

import Base_Class.Base;

public class SearchPage extends Base implements SearchPageInterfaceElements {

	@FindBy(xpath = search_xpath)
	private WebElement search;
 

    @FindBy(xpath = laptop_xpath)
    private WebElement laptopselect;

    @FindBy(xpath = cart_xpath)
    private WebElement Addtocart;
	
    public SearchPage() {
		PageFactory.initElements(driver, this);
    }
	
    public void searchProduct() throws InterruptedException {
    	   Thread.sleep(5000);
        clickElement(search);
        Thread.sleep(3000); 
        clickElement(laptopselect);
        Thread.sleep(3000);
        clickElement(Addtocart);
        Thread.sleep(3000);
     
		Alert alert= driver.switchTo().alert();
        System.out.println("Alert Message: " + alert.getText());
        alert.accept();
    }

    }

