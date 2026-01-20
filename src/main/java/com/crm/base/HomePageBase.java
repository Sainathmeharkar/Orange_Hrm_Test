package com.crm.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;

public class HomePageBase{

	public static WebDriver d= null;
	public static String browser = "chrome";
	@BeforeClass
	public void precondition() {
		if(browser.equals("chrome")) {	
			d = new ChromeDriver();
		}else if(browser.equals("firefox")) {
			d =new FirefoxDriver();
		}else if (browser.equals("edge")) {
			d=new EdgeDriver();
		}
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10, 0));
	}
	
}
