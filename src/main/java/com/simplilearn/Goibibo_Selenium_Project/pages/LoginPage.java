package com.simplilearn.Goibibo_Selenium_Project.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.simplilearn.Goibibo_Selenium_Project.utils.Log;

public class LoginPage extends BasePage{
	
	//Define all login page elements
	@FindBy(name="username")                   // locators username
	public WebElement login_username;
	
	@FindBy(name="password")                    // locator for password
	public WebElement login_password;
	
	@FindBy(tagName="button")                     // locator for login button
	public WebElement login_button;
	
	@FindBy(xpath="//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")    // locator for invalid login error message
	public WebElement login_invalid_credentials_label;
	
	
	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	
	

}