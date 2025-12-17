package Functional;



import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
  
import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.crm.BaseClass.BaseClassLogin;
import com.crm.FileUtility.ReadFromExcelForLogin;
import com.crm.POM.PomLogin;

public class Login extends BaseClassLogin{
	@Test
	public void tc_001() throws InterruptedException
	{
		PomLogin log = new PomLogin(driver);
		
		boolean output = log.username().isEnabled();
		assertTrue(output,"username is disabled and defect is found");
		Thread.sleep(2000);
	}
	public void tc_002() throws EncryptedDocumentException, IOException
	{
		String wrongUser = ReadFromExcelForLogin.readExcel(1,1,"login");
		String wrongPass = ReadFromExcelForLogin.readExcel(1,2,"login");
		PomLogin log = new PomLogin(driver);
		log.username(wrongUser);
		log.username(wrongPass);
		log.LoginButton();
		List<WebElement> errorbox = driver.findElements(By.xpath("//div[contains(@class,'oxd-alert oxd-alert--error')]"));
		System.out.println(errorbox.isEmpty());
		assertFalse(errorbox.isEmpty(),"login is sucessfule defect is found");
	}
}
