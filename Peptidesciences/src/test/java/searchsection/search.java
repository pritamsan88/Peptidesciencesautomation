package searchsection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.Homepagesearchprooductpom;
import pageobjectmodel.searchsectionpageobject;

public class search {

	WebDriver driver = null;
	searchsectionpageobject searchfunctionlaity;
	Homepagesearchprooductpom home;

	@Parameters("browser")
	@BeforeTest
	public void browseropen(@Optional("chrome") String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();

		} else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		searchfunctionlaity = new searchsectionpageobject(driver);

	}

	@Test(priority = 1)
	public void urlopen() {
		System.out.println("Test Started");
		searchfunctionlaity.urlopenmaximize();

	}

	@Test(priority = 2)
	public void searbartesting() throws InterruptedException {
		System.out.println("Negative testing");
		searchfunctionlaity.negativesearchbartest();
		Thread.sleep(1000);
	}

	@Test(priority = 3)
	public void randomsearchaddtocart() throws InterruptedException {

		System.out.println("randomsearch&addtocat");
		searchfunctionlaity.positivetesting();
		Thread.sleep(1000);

	}

	@Test(priority = 4)
	public void randommoreproductaddtocart() throws InterruptedException {
		searchfunctionlaity.positivemultipleproductaddtocart();
		Thread.sleep(1000);
	}

	@Test(priority = 5)
	public void homepageproductaddtocart() throws InterruptedException {
		home = new Homepagesearchprooductpom(driver);
		home.gotohomepage();
		home.gotopopulerproducts();
		home.gotopopulerproduct();
		searchfunctionlaity.gottocart();
		searchfunctionlaity.clickoncart();
		searchfunctionlaity.scrollcartdrawer();
	}

	@AfterTest
	public void teardown() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println("Search functionality testing completed");
		if (driver != null)
			driver.quit();
	}

}
