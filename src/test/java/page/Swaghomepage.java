package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Swaghomepage {
	WebDriver driver;
 
	@FindBy(xpath="//span[@class='title']")
	WebElement Title;
	
	@FindBy(xpath="//select[@class='product_sort_container']")
	WebElement sortproduct;
	
	@FindBy(id="add-to-cart-test.allthethings()-t-shirt-(red)")
	WebElement addtocart;
	
	@FindBy(id="shopping_cart_container")
	WebElement cart;
	
	public Swaghomepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void verify(String expTitle)
	{
		Assert.assertEquals(expTitle,Title.getText());
		System.out.println("Title is:" + Title.getText());
	}
	public void linkcount()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Number of links:"+li.size());
	}
	public void dropdown(String text)
	{
		Select sort=new Select(sortproduct);
		sort.selectByContainsVisibleText(text);
	}
	public void addTocart()
	{
		Assert.assertTrue(addtocart.isEnabled());
		Assert.assertEquals(addtocart.getText(), "Add to cart");
		System.out.println("Add to cart is enabled as"+addtocart.getText());
		addtocart.click();
	}
	public void cartIcon()
	{
		cart.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("cart"));
		String expurl="https://www.saucedemo.com/cart.html";
		String acturl=driver.getCurrentUrl();
		Assert.assertEquals(expurl, acturl);
	}

}
