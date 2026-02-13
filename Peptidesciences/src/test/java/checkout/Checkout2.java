package checkout;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.searchsectionpageobject;
import pageobjectmodel2.Loginandwishlist;

public class Checkout2 {

	WebDriver driver;
	searchsectionpageobject searchfunctionlaity;
	Loginandwishlist login;

	@BeforeTest
	public void broweropen() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		searchfunctionlaity = new searchsectionpageobject(driver);
		login = new Loginandwishlist(driver);
		driver.get("https://updates.futuristicbug.com/peptidesciences/peptidesciences_wordpress/");
		driver.manage().window().maximize();

	}

	@Test(priority = 1)
	public void selectedproductcart() throws InterruptedException {
		System.out.println("Test Started");
		// searchfunctionlaity.urlopenmaximize();
		searchfunctionlaity.positivetesting();
		searchfunctionlaity.positivemultipleproductaddtocart();
		searchfunctionlaity.pagereload();
		searchfunctionlaity.gottocart();
		searchfunctionlaity.clickoncart();
		searchfunctionlaity.scrollcartdrawer();

	}

	@Test(priority = 2)
	public void nextstep() {
		searchfunctionlaity.incarttextprintedprice();

		searchfunctionlaity.buynowbutton();
		searchfunctionlaity.loginbutton();
		login.checkoutlogin();
		login.checkoutdetails();
		login.checkoutdetails2();
	}
	@Test(priority = 3)
	public void placeorder()
	{
		login.clickplaceorder();
	}

	@AfterMethod(alwaysRun = true)
	public void capturedscreenshopt(ITestResult result) {
		try {
			if (result.getStatus() == ITestResult.FAILURE && driver != null) {

				File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				File destFile = new File(
						"C:\\Users\\ETPL-DTP-020\\eclipse-workspace\\Peptidesciences\\screenshot\\failure.png");

				// File dest = new File(System.getProperty("user.dir") + "\\screenshot\\" +
				// result.getName() + "_"
				// + System.currentTimeMillis() + ".png");

				// dest.getParentFile().mkdirs();
				FileUtils.copyFile(src, destFile);
			}
		} catch (Exception e) {
			System.out.println("Screenshot skipped: " + e.getMessage());
		}

	}

}
