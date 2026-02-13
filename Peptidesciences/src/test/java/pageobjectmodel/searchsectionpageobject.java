package pageobjectmodel;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class searchsectionpageobject {

	WebDriver driver;
	@FindBy(xpath = "//input[@placeholder='Search products...']")
	WebElement searchbar;
	// WebDriverWait wait;
	@FindBy(css = " div.d-none.d-lg-block.saerch_wrp > div > ul>li")
	List<WebElement> listofsearchresult;

	@FindBy(xpath = "//button[@type='submit']/span")
	WebElement addtocart;

	@FindBy(xpath = "//a[@href='#' and contains(normalize-space(.),'Upcoming Events')]")
	WebElement uppcomingevents;
	@FindBy(css = "#cart_toggle > img")
	WebElement headercarticon;
	@FindBy(css = " div.addingtocartTextwrppr > p")
	WebElement suscess;
	@FindBy(css = "#cart_count_sidebar")
	WebElement totalcartitemnumber;
	@FindBy(css = "#cart_product_acco > div > div.cart_sidepanel_cnct > div.cart_sidepanel_cnct_dtl > h2 > a")
	List<WebElement> listofcatitems;
	@FindBy(css = "div.addcrt_wrap>h6")
	List<WebElement> incartpageitemprice;
	@FindBy(css = "div.addcrt_wrap > div > input")
	List<WebElement> incartpageitquantity;
	@FindBy(css = " div.cart_sidepanel_cnct_dtl > button")
	List<WebElement> cartitemdelete;
	@FindBy(css = "#cart_buttons_wrp > div.total_wrp>h6")
	WebElement incartdetailstotaltext;
	@FindBy(css = "#total_ammount > span > bdi")
	WebElement totalpricetext;
	@FindBy(xpath = "//a[text()='Buy Now']")
	WebElement Buynowbutton;
	@FindBy(xpath = "//a[text()='Log in']")
	WebElement checkoutloginbutton;

	public searchsectionpageobject(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void urlopenmaximize() {
		driver.get("https://updates.futuristicbug.com/peptidesciences/peptidesciences_wordpress/");
		driver.manage().window().maximize();

	}

	public void negativesearchbartest() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(3));

		wait.until(ExpectedConditions.visibilityOf(searchbar));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", searchbar);
		// searchbar.clear();
		searchbar.sendKeys("!@#$%^&");
		Thread.sleep(500);

		/* 3️⃣ Wait for search results */
		wait.until(ExpectedConditions.visibilityOfAllElements(listofsearchresult));

		/* 4️⃣ Validate search results */
		for (WebElement webElement : listofsearchresult) {

			String ele = webElement.getText().trim();

			if (ele.isEmpty()) {
				continue;
			}

			if (ele.contains("No products found")) {
				System.out.println("Search result :- " + ele);
				searchbar.clear();
				Thread.sleep(1000);
				break;
			} else {
				System.out.println("Search result present product :- " + ele);
			}
		}
	}

	public void positivetesting() throws InterruptedException {

		// By suggestionLocator = By.cssSelector("div.d-none.d-lg-block.saerch_wrp > div
		// > ul>li");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(3));
		wait.until(ExpectedConditions.visibilityOf(searchbar));
		searchbar.sendKeys("10mg");
		searchbar.clear();
		searchbar.sendKeys("Retra");
		// Thread.sleep(500);
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofMinutes(10));
		wait2.until(ExpectedConditions.visibilityOfAllElements(listofsearchresult));
		Thread.sleep(1000);
		for (int i = 0; i <= listofsearchresult.size(); i++) {
			Random ran = new Random();
			WebElement randomSuggestion = listofsearchresult.get(ran.nextInt(listofsearchresult.size()));

			System.out.println("Selected: " + randomSuggestion.getText());
			randomSuggestion.click();
			Thread.sleep(1000);
			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("arguments[0].scrollIntoView(true);", addtocart);
			Thread.sleep(1000);

			addtocart.click();

			Thread.sleep(1000);
			wait.until(ExpectedConditions.visibilityOf(suscess));
			String alert = suscess.getText().trim();
			String expected = "Successfully added to cart!";
			Assert.assertEquals(alert, expected);

			js.executeScript("arguments[0].scrollIntoView(true);", headercarticon);
			wait.until(ExpectedConditions.visibilityOf(headercarticon));
			String count = driver.findElement(By.id("header-cart-count")).getText().trim();
			if (Integer.parseInt(count) > 0) {
				System.out.println("Product added to the cart :-" + count);
				searchbar.clear();

			} else {
				System.out.println("Product not added to the cart :-" + count);

			}

		}

	}

	public void positivemultipleproductaddtocart() throws InterruptedException {

		// for (int j = 0; j <= 1; j++) {

		// Search

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		wait.until(ExpectedConditions.visibilityOf(searchbar));
		searchbar.sendKeys("5mg");
		searchbar.clear();
		searchbar.sendKeys("5mg");
		Thread.sleep(500);
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofMinutes(2));
		wait2.until(ExpectedConditions.visibilityOfAllElements(listofsearchresult));
		Thread.sleep(1000);
		for (int i = 0; i < listofsearchresult.size(); i++) {
			Random ran = new Random();
			List<WebElement> searchresult = listofsearchresult;
			WebElement randomSuggestion = searchresult.get(ran.nextInt(searchresult.size()));

			System.out.println("Selected: " + randomSuggestion.getText());
			randomSuggestion.click();
			Thread.sleep(1000);
			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("arguments[0].scrollIntoView(true);", addtocart);
			Thread.sleep(1000);

			addtocart.click();

			Thread.sleep(1000);
			wait.until(ExpectedConditions.visibilityOf(suscess));
			String alert = suscess.getText().trim();
			String expected = "Successfully added to cart!";
			Assert.assertEquals(alert, expected);

			js.executeScript("arguments[0].scrollIntoView(true);", headercarticon);
			wait.until(ExpectedConditions.visibilityOf(headercarticon));
			String count = driver.findElement(By.id("header-cart-count")).getText().trim();
			if (Integer.parseInt(count) > 1) {
				System.out.println("Product added to the cart :-" + count);

			} else {
				System.out.println("Product not added to the cart :-" + count);

			}

		}

		// }

	}

	public void gottocart() throws InterruptedException {
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", headercarticon);
		Thread.sleep(1000);
		String count = driver.findElement(By.id("header-cart-count")).getText().trim();
		if (Integer.parseInt(count) > 1) {
			System.out.println("Finally checking total product added to the cart :-" + count);

		} else {
			System.out.println("Product not added to the cart :-" + count);

		}

	}

	public void clickoncart() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", headercarticon);
		Thread.sleep(2000);
		String Totalitemcount = totalcartitemnumber.getText().trim();
		System.out.println(
				"Before clicking to cart details section checking total number added to the cart :->" + Totalitemcount);
		Thread.sleep(1000);

	}

	public void deletecartitem() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));

		// decide how many items you want to delete
		// int itemsToDelete = 3;

		for (int i = 0; i < cartitemdelete.size(); i++) {
			List<WebElement> deleteButtons = cartitemdelete;
			if (deleteButtons.isEmpty()) {
				System.out.println("🛑 No more items in cart");
				break;
			}

			// always wait for the first delete icon
			wait.until(ExpectedConditions.elementToBeClickable(deleteButtons.get(0)));

			WebElement delete = deleteButtons.get(0);

			js.executeScript("arguments[0].click();", delete);

			wait.until(ExpectedConditions.stalenessOf(delete));

			Thread.sleep(500); // allow cart to refresh
		}

		/*
		 * for (int i = 0; i < cartitemdelete.size(); i++) { /*JavascriptExecutor js =
		 * (JavascriptExecutor) driver; WebDriverWait wait = new WebDriverWait(driver,
		 * Duration.ofSeconds(120));
		 * wait.until(ExpectedConditions.visibilityOfAllElements(cartitemdelete));
		 * WebElement delete = cartitemdelete.get(i);
		 * js.executeScript("arguments[0].click();", delete); //delete.click();
		 * Thread.sleep(500);
		 * 
		 * 
		 * }
		 */
	}

	public void scrollcartdrawer() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		wait.until(ExpectedConditions.visibilityOfAllElements(listofcatitems));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		/*
		 * for (int i = 1; i <= listofcatitems.size(); i++) {
		 * System.out.println(listofcatitems.size()); WebElement
		 * ele=listofcatitems.get(i);
		 * js.executeScript("arguments[0].scrollIntoView(true)", ele);
		 * 
		 * 
		 * }
		 */
		for (int i = 0; i < listofcatitems.size(); i++) {
			WebElement product = listofcatitems.get(i);
			String Addedcartproduct = product.getText().trim();
			System.out.println("Added product in the cart :----- " + Addedcartproduct);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", product);
			Thread.sleep(500);

			WebElement price = incartpageitemprice.get(i);
			String productPrice = price.getText().trim();
			System.out.println("Added cart item price :-------- " + productPrice);
			WebElement quantity = incartpageitquantity.get(i);
			String cartquantity = quantity.getDomAttribute("value");
			System.out.println("total quantity added to the cart :------ " + cartquantity);

			Thread.sleep(500);
		}

	}

	public void pagereload() throws InterruptedException {
		Thread.sleep(2000);
		driver.navigate().refresh();
	}

	public void incarttextprintedprice() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		wait.until(ExpectedConditions.visibilityOf(incartdetailstotaltext));
		String pricetext = incartdetailstotaltext.getText().trim();
		wait.until(ExpectedConditions.visibilityOf(totalpricetext));
		String fullPrice = totalpricetext.getText().replace("\n", "").trim();
		System.out.println("Total cart price :-" + pricetext + "-" + fullPrice);

	}

	public void buynowbutton() {
		Buynowbutton.click();
		String currentpageurl = driver.getCurrentUrl();
		System.out.println(currentpageurl);
		Assert.assertTrue(currentpageurl.contains("/checkout/"), "We are not prsent in checkout page");
	}

	public void loginbutton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		wait.until(ExpectedConditions.elementToBeClickable(checkoutloginbutton));
		checkoutloginbutton.click();
	}

}
