package test;

import org.testng.annotations.Test;

import baseclass.Saucdbaseclass;

public class Swaghometest extends Saucdbaseclass {
	@Test
	public void product()
	{
		test=extent.createTest("SauceDemo-Product");
		product.verify("Products");
		product.dropdown("Price(low to high)");
		product.addTocart();
		product.cartIcon();
	}

}
