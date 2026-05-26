package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import baseclass.Saucdbaseclass;

public class Swaghometest extends Saucdbaseclass {
	@Test
	public void product()
	{
		  product.verify("Products");
		product.dropdown("Price (low to high)");
		product.addTocart();
		product.cartIcon();
	
	}

}
