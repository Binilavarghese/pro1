package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Swagcartpage {
	WebDriver driver;

	@FindBy(id="remove-test.allthethings()-t-shirt-(red)")
	WebElement remove;
	

	@FindBy(xpath="//span[@class='title']")
	WebElement title;
	
	@FindBy(id="continue-shopping")
	WebElement continueShopping;
	
	@FindBy(id="continue-shopping")
	WebElement continuebtn;
	
	@FindBy(id="checkout")
	WebElement checkout;
	
	public Swagcartpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void verify()
	{
		 Assert.assertEquals(remove.getText(),"Remove");
		Assert.assertEquals(title.getText(),"Your cart");
		Assert.assertTrue(continuebtn.isDisplayed(), "continue is not display");
	}
	public void check()
	{
		checkout.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("checkout"));
	}
}
