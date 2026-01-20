package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage {

	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement admin;
	@FindBy(xpath = "//span[@class ='oxd-userdropdown-tab']")
	private WebElement user;
	@FindBy(xpath = "(//a[@role='menuitem'])[4]")
	private WebElement logout;
	
	public homepage(WebDriver d) {
		PageFactory.initElements(d, this);
	}

	public WebElement getAdmin() {
		return admin;
	}

	public WebElement getUser() {
		return user;
	}

	public WebElement getLogout() {
		return logout;
	}
	
	
}
