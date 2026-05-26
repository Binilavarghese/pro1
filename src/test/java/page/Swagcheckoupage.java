package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Swagcheckoupage {
	WebDriver driver;
	
	@FindBy(id="first-name")
	WebElement firstname;
	
	@FindBy(id="last-name")
	WebElement lastname;

	@FindBy(id="postal-code")
	WebElement postalcode;
	
	@FindBy(id="continue")
	WebElement continueBtn;
	
	@FindBy(id="finish")
	WebElement finish;
	
	@FindBy(id="checkout")
	WebElement checkout;
	
	@FindBy(xpath="//span[@class='title']")
	WebElement title;
	
	public Swagcheckoupage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void info()
	{
		firstname.sendKeys("Sera");
		lastname.sendKeys("Maya");
		postalcode.sendKeys("23134");
		continueBtn.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("checkout-step-two"));
	}
	/*public void checkOut()
	{
		checkout.click();
	}*/
	public void finish()
	{
		finish.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElement(title, "Checkout: Complete!"));
	}
}
