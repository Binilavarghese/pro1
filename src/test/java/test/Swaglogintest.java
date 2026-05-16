package test;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseclass.Saucdbaseclass;

public class Swaglogintest extends Saucdbaseclass {
	
	@Test
	public void login()
	{
		test=extent.createTest("ValidSauceDemo-Login");
		SDlogin.verifyTitle("Swag Labs");
		SDlogin.setValues("standard_user", "secret_sauce");
		SDlogin.loginclick();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("inventory"));
		String expurl="https://www.saucedemo.com/inventory.html";
		
		String acturl=driver.getCurrentUrl();
		Assert.assertEquals(expurl, acturl);
	}
	//@Test
	//public void Alerttest()
	//{
	//	driver.findElement(By.xpath("html/body/input[1]")).click();
	//	Alert a=driver.switchTo().alert();
	//	String alertText=a.getText();
	//	a.accept();

}
