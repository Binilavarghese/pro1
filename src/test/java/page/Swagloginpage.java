package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class Swagloginpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"user-name\"]")
	WebElement username;

	@FindBy(xpath="//*[@id=\"password\"]")
	WebElement pasword;
	
	@FindBy(xpath="//*[@id=\"login-button\"]")
	WebElement login;
	
	public Swagloginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void verifyTitle(String expectedTitle)
	{
		if(driver.getTitle().equalsIgnoreCase(expectedTitle))
		{
	System.out.println("Title is"+driver.getTitle());
		}
		 else
		    {
		        System.out.println("Invalid Title");
		    }
		
	}
	public void setValues(String uname, String pswd)
	{
		username.clear();
		username.sendKeys(uname);
		pasword.clear();
		pasword.sendKeys(pswd);
		
	}
	
	  public void loginclick()
	    {
	        login.click();
	        Reporter.log("Login successful");
	    }
	

	
}
