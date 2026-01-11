package com.projectobjectmanager;

import com.pageobjectmodel.Checkoutpage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	private LoginPage loginPage;
	private FileReaderManager fileReader;
    private static PageObjectManager pageObjectManager;
    private SearchPage searchPage;
    private Checkoutpage checkoutpage;
    
    public LoginPage getLoginPage() {
       if (loginPage == null) {
           loginPage =new LoginPage();
       }
     return loginPage;
 }
   public FileReaderManager getFileReader() {
       if (fileReader == null) {
           fileReader = new FileReaderManager();
       }
	return fileReader;
}
  public static PageObjectManager getPageObjectManager() {
      if (pageObjectManager == null) {
          pageObjectManager = new PageObjectManager();
        }
	return pageObjectManager;
}
public SearchPage getSearchPage() {
     if (searchPage == null) {
         searchPage = new SearchPage();
  }
   return searchPage;
}
public Checkoutpage getCheckoutpage() {
	if(checkoutpage == null) {
		checkoutpage = new Checkoutpage();
	}
	return checkoutpage;
	}
}
	
