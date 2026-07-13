package Baselaunchpack;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BrowserClass {
	
	public static WebDriver driver;

	public static Properties obj;
	@BeforeClass
	public void launchbro() throws IOException, InterruptedException {
		
		
		
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\rekri\\Downloads\\Ornghrm\\Browser\\msedgedriver.exe");
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--headless=new");
		options.addArguments("--disable-gpu");
		options.addArguments("--no-sandbox");
		options.addArguments("--disable-dev-shm-usage");
		driver = new EdgeDriver(options);
		driver.manage().window().maximize();
		Thread.sleep(2000);
//
		
		
		//System.out.println(od.getProperty("T"));
		


		

	}
	
	
	
	@AfterClass
	public void clobrow(){
		
		driver.quit();
		System.out.println("Test Case executed Successfully");
	}
	


}
