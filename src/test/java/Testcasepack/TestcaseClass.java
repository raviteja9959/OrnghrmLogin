package Testcasepack;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Baselaunchpack.BrowserClass;
import Pagepack.PageClass;
import Utilitypack.UtilityClass;

public class TestcaseClass extends BrowserClass{	
	
	@DataProvider            //- picking data fromexcelsheet for dataproider
	public Object[][] ldt() throws IOException{
		
		UtilityClass u = new UtilityClass();
		return u.exceldata("logdetails");
		
		
	}
	
	@Test(dataProvider = "ldt")
	public void testcase1(String Username, String Password) {
		PageClass h = new PageClass(driver);
		try {
			h.Logintesto(Username, Password);
		}
		catch (InterruptedException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	

}
