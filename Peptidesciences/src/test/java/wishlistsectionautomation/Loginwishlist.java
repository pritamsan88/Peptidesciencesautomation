package wishlistsectionautomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.searchsectionpageobject;
import pageobjectmodel2.Loginandwishlist;

public class Loginwishlist {
	WebDriver driver=null;
	searchsectionpageobject search;
	Loginandwishlist wishlist;
	
	@Parameters("browser")
	@BeforeTest
	public void browseropen(@Optional("edge") String browser )
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			
		}
		
		//driver=new EdgeDriver();
		search=new searchsectionpageobject(driver);
		
	}
	
	@Test(priority = 1)
	public void openprojecturl()
	{
		System.out.println("Testing Started");
		search.urlopenmaximize();
		
		
	}
	@Test(priority = 2)
	public void gotoallproductlistingpage() throws InterruptedException
	{
		wishlist= new Loginandwishlist(driver);
		wishlist.gotopupulerpeptide();
		wishlist.login();
		
		
	}
	@Test(priority = 3)
	public void clickonwishlist() throws InterruptedException
	{
		wishlist.gotopupulerpeptideafterlogin();
	}
	@Test(priority = 4)
	public void gotowishlistsection() throws InterruptedException
	{
		wishlist.gotowishlist();
		wishlist.scrollwishlistdrawer();
		wishlist.movetoelementintocart();
		wishlist.closedrawer();
		search.clickoncart();
		search.deletecartitem();
		
	}
	
	@AfterTest
	public void browserteardown() throws InterruptedException
	{
		Thread.sleep(3000);
		System.out.println("Search functionality testing completed");
		if (driver != null)
			driver.quit();
	}

}
