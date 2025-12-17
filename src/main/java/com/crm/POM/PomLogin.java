package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomLogin {
	@FindBy(name = "username") 
	private WebElement username;  //username is stored
	public WebElement username()
	{
		return username;
	}

	@FindBy(css = "input[type='password']")  //here u will not get any cssSelector but only css
	private WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login_button;

	@FindBy(xpath = "//p[text()='forgot your password?']")
	private WebElement forgot_password;

	public  PomLogin(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void username(String data) {
		username.sendKeys(data);
	}
	public void password(String data){
		password.sendKeys(data);
	}
	public void LoginButton() {
		login_button.click();
	}
	public void forgotpassword(String data) {
		forgot_password.click();
	}
}
