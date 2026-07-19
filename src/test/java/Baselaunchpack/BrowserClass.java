package Baselaunchpack;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import Utilitypack.UtilityClass;

public class BrowserClass {
	
	public  WebDriver driver;

	public static Properties obj;
	@Parameters({"browser"})
	@BeforeClass
	public void launchbro(String browser) throws IOException, InterruptedException {
		
		if(browser.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\rekri\\Downloads\\Ornghrm\\Browser\\msedgedriver.exe");
			driver = new EdgeDriver();


		}
		else if(browser.equalsIgnoreCase("chrome")) {
			
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\rekri\\Downloads\\Ornghrm\\Browser\\chromedriver.exe");
			driver = new ChromeDriver();

		}
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		UtilityClass u = new UtilityClass();
		  

		  
		  String url = u.property("URLO");
		  driver.get(url);

		


		

	}
	
	
	
	@AfterClass
	public void clobrow(){
		
		driver.quit();
		System.out.println("Test Case executed Successfully");
	}
	


}
