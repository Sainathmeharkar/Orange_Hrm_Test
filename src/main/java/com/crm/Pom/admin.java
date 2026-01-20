package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class admin {
	@FindBy(xpath = "//div[@class='orangehrm-header-container']/button")
	private WebElement add;
	@FindBy(xpath = "//div[@class='oxd-select-wrapper']")
	private WebElement userrole;
	@FindBy(xpath = "(//div[@class='oxd-select-wrapper']))[2]")
	private WebElement status;
	@FindBy(xpath = "//input[@type='password']")
	private WebElement pass;
	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirmpass;
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement empname;
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement username;
	  
	public admin(WebDriver d) {
		PageFactory.initElements(d,this);
	}

	public WebElement getAdd() {
		return add;
	}

	public WebElement getUserrole() {
		return userrole;
	}

	public WebElement getStatus() {
		return status;
	}

	public WebElement getPass() {
		return pass;
	}

	public WebElement getConfirmpass() {
		return confirmpass;
	}

	public WebElement getEmpname() {
		return empname;
	}

	public WebElement getUsername() {
		return username;
	}
	
	
}
