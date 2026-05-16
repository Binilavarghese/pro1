package test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import baseclass.Saucdbaseclass;

public class Swagcartest extends Saucdbaseclass{
	WebDriver driver;

	@Test
	public void cart()
	{
		test=extent.createTest("SauceDemo-Cart");
		cart.verify();
		cart.check();
	}
}
