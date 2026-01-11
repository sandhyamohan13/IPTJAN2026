package com.testng;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import Base_Class.Base;
 
public class CrossBrowserTestNG extends Base {
	
@Test(enabled = false)
private void firefoxBrowser() {
	launchBrowser("firefox");
	launchUrl("https://www.google.com/");
	System.out.println("BROWSER ID: " +Thread.currentThread().getId());
	 terminateBrowser();
}
@Test
private void chromeBrowser() {
	launchBrowser("chrome");
	launchUrl("https://www.google.com/");
	System.out.println("BROWSER ID: " +Thread.currentThread().getId());
	 terminateBrowser();
}
@Ignore 
@Test
private void edgeBrowser() {
	launchBrowser("edge");
	launchUrl("https://www.google.com/");
	System.out.println("BROWSER ID: " +Thread.currentThread().getId());
	 terminateBrowser();
}

}

