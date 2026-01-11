package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelements.LoginPageInterfaceElements;
import com.projectobjectmanager.PageObjectManager;

import Base_Class.Base;

public class LoginPage extends Base implements LoginPageInterfaceElements {

	@FindBy(xpath = Login_xpath)
    private WebElement login;

    @FindBy(id = userName_id)
    private WebElement username;

    @FindBy(css = password_css)
    private WebElement password;

    @FindBy(xpath = signin_xpath)
    private WebElement signin;

    @FindBy(id = title_id)
    private WebElement title;

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    public void validLogin() throws InterruptedException, IOException {
        clickElement(login);
        Thread.sleep(3000);
        passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
        clickElement(signin);
        Thread.sleep(3000);
        getText(title);
    }

	private void getText(WebElement title2) {
		// TODO Auto-generated method stub
		
	}
}
	


