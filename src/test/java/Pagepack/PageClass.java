package Pagepack;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilitypack.UtilityClass;

public class PageClass {
	
	WebDriver driver;
	public PageClass(WebDriver driver) {
		this.driver = driver;
		
	}
	
	By username = By.xpath("//input[@name = 'username']");
	By password = By.xpath("//input[@name= 'password']");
	By loginbt = By.xpath("//button[@type = 'submit']");
	
	//addemployee locators
	
	By pim = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span");
	By addemp = By.xpath("//a[text() = 'Add Employee']");
	By firstn = By.xpath("//input[@name = 'firstName']");
	By middlen = By.xpath("//input[@name = 'middleName']");
	By lastn = By.xpath("//input[@name = 'lastName']");
	By empphoto = By.xpath("//img[@class= 'employee-image']");
	By empid = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input");
	By save = By.xpath("//button[@type = 'submit']");
	
	By adming = By.xpath("//span[text() = 'Admin']");
	By job = By.xpath("//span[text() = 'Job ']");
	By empstatus = By.xpath("//a[text() = 'Employment Status']");
	By checkb = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[3]/div/div[2]/div[5]/div/div[1]/div/div/label/span/i");
	By editbut = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[3]/div/div[2]/div[5]/div/div[3]/div/button[2]");
	
	
	

	
  
  public void Logintesto(String Username, String Password) throws InterruptedException, IOException {
	  
	  
	  UtilityClass u = new UtilityClass();
	  

	  
	  String URL = u.property("URLO");
	  driver.get(URL);
	  
	  
	  
	  
	 

	  u.waitforelement(driver, username).sendKeys(Username);
	  u.waitforelement(driver, password).sendKeys(Password);
	  
	  
	  driver.findElement(loginbt).click();
	  
	  Thread.sleep(5000);
	  u.screenshot(driver, "afterlogin");
	  
	  
	  Thread.sleep(10000);
  }


}
