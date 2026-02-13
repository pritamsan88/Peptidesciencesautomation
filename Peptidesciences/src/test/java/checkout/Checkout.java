package checkout;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.searchsectionpageobject;
import pageobjectmodel2.Loginandwishlist;

public class Checkout {

	WebDriver driver = null;
	searchsectionpageobject searchfunctionlaity;
	Loginandwishlist login;

	
	@BeforeTest
	public void broweropen() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		searchfunctionlaity = new searchsectionpageobject(driver);
		login = new Loginandwishlist(driver);
	}
	
	@Test(priority = 1)
	public void selectedproductcart() throws InterruptedException {
		System.out.println("Test Started");
		searchfunctionlaity.urlopenmaximize();
		searchfunctionlaity.positivetesting();
		searchfunctionlaity.positivemultipleproductaddtocart();
		searchfunctionlaity.pagereload();
		searchfunctionlaity.gottocart();
		searchfunctionlaity.clickoncart();
		searchfunctionlaity.scrollcartdrawer();
		searchfunctionlaity.incarttextprintedprice();
		searchfunctionlaity.buynowbutton();
		searchfunctionlaity.loginbutton();
		

	}

	@Test(priority = 2)
	public void gotocheckoutpage() throws InterruptedException {
		login.checkoutlogin();
		login.checkoutdetails();
		login.checkoutdetails2();
		
	}

	@AfterTest
	public void exit() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println(" Functionality testing completed");
		if (driver != null)
			driver.quit();
	}

}
