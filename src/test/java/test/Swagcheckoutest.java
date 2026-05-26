package test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import baseclass.Saucdbaseclass;

public class Swagcheckoutest extends Saucdbaseclass {
	

	WebDriver driver;
	
	@Test
	public void checkout()
	{
		test=extent.createTest("SauceDemo=checkout");
		//checkout.checkOut();
		checkout.info();
		checkout.finish();
	}
}
