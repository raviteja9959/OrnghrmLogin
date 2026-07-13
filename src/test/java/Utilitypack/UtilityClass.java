package Utilitypack;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UtilityClass {
	
public Object[][] exceldata(String sheetname) throws IOException {
		
	    FileInputStream fx = new FileInputStream("C:\\Users\\rekri\\Downloads\\Ornghrm\\src\\test\\data\\Ornghrmtestdatapack\\testxcel.xlsx");
		XSSFWorkbook p = new XSSFWorkbook(fx);
		XSSFSheet sht = p.getSheet(sheetname);
		int row = sht.getLastRowNum();
		int col = sht.getRow(0).getLastCellNum();
		Object k[][] = new Object[row][col];
		for(int i=1; i<=row; i++) {
			for(int j=0; j<col; j++) {
				k[i-1][j] = sht.getRow(i).getCell(j).toString();
			}
		}
		p.close();
		return k;
	}
	
public WebElement waitforelement(WebDriver driver, By locator) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
}

public String property(String Key) throws IOException {
	FileInputStream fo = new FileInputStream("C:\\Users\\rekri\\Downloads\\Orange\\Orange\\src\\test\\data\\Testdatapack\\logintestdata");
	Properties obj = new Properties();
	obj.load(fo);
	return obj.getProperty(Key);
	
}

public void screenshot(WebDriver driver, String o) throws IOException {
	File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	File k = new File("C:\\Users\\rekri\\Downloads\\Ornghrm\\TestEvidences" + o + ".jpg");
	FileHandler.copy(s, k);
}

}
