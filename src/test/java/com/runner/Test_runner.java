package com.runner;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.projectobjectmanager.PageObjectManager;

import Base_Class.Base;

public class Test_runner extends Base{

	
public static void main(String[] args) throws AWTException, InterruptedException, IOException {
        
        
        launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url")); 
        PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
        PageObjectManager.getPageObjectManager().getSearchPage().searchProduct();
        PageObjectManager.getPageObjectManager().getCheckoutpage().CheckoutProduct();
        
        
    }
}