package pageobjectmodel2;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Loginandwishlist {
	WebDriver driver;

	@FindBy(xpath = "//div[@class='top-header']/div[3]/div/ul/li[2]/a")
	WebElement headerpopulerpeptides;
	@FindBy(css = "#mCSB_1_container > div > a")
	List<WebElement> listofpopularproductcategories;
	@FindBy(css = " div.prd_card_img > a")
	List<WebElement> listofselectedpopulerproducts;
	WebDriverWait wait;
	@FindBy(css = "#username")
	WebElement loginemailaddress;
	@FindBy(css = "#password")
	WebElement loginpassword;
	// button[text()='Log in']
	@FindBy(xpath = "//button[text()='Log in']")
	WebElement loginbutton;
	@FindBy(css = "#whiselist_toggle > img")
	WebElement headerwishlistsection;
	@FindBy(css = "#wishlist_product_acco > div > div.cart_sidepanel_cnct > div.cart_sidepanel_cnct_dtl > h2 > a")
	List<WebElement> listofcatitems;
	@FindBy(css = "div.addcrt_wrap>h6")
	List<WebElement> incartpageitemprice;
	@FindBy(css = "div.addcrt_wrap > div > input")
	List<WebElement> incartpageitquantity;
	@FindBy(xpath = "//a[contains(text(),'Move to Cart')]")
	List<WebElement> movetocartbutton;
	@FindBy(css = "#wishlistSidepanel > div.cart_sidepanel_hdr > div.closeSidebarBtnwrppr > button > svg > path")
	WebElement closebutton;
	@FindBy(xpath = "//div[text()='Place Order']")
	WebElement placeorder;

	public Loginandwishlist(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void gotopupulerpeptide() throws InterruptedException {
		wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.elementToBeClickable(headerpopulerpeptides));
		headerpopulerpeptides.click();
		Thread.sleep(1000);
		Random randi = new Random();
		int randomIndex = randi.nextInt(listofpopularproductcategories.size());
		WebElement ele2 = listofpopularproductcategories.get(randomIndex);
		String eletext = ele2.getText().trim();
		System.out.println("🎯 Random Product Selected: " + eletext);
		ele2.click();
		Thread.sleep(1000);
		Actions actions = new Actions(driver);

		int randomIndex2 = randi.nextInt(listofselectedpopulerproducts.size());
		WebElement ele3 = listofselectedpopulerproducts.get(randomIndex2);
		WebElement productcard = ele3.findElement(By.xpath("./ancestor::div[contains(@class,'prd_card')]"));
		actions.moveToElement(productcard).perform();
		WebElement wishlist = driver.findElement(By.cssSelector(" div.gotoaccount > svg"));
		try {
			if (wishlist.isDisplayed()) {
				wishlist.click();
				System.out.println("wishlist option clicked");
				String currenturl = driver.getCurrentUrl();
				Assert.assertTrue(currenturl.contains("/my-account/"), "URL does not contain expected text: wishlist");

			}

		} catch (Exception e) {
			System.out.println("wishlist option not available");
		}

	}

	public void gotopupulerpeptideafterlogin() throws InterruptedException {

		Random randi = new Random();
		int randomIndex = randi.nextInt(listofpopularproductcategories.size());
		WebElement ele2 = listofpopularproductcategories.get(randomIndex);
		String eletext = ele2.getText().trim();
		System.out.println("🎯 Random Product Selected: " + eletext);
		ele2.click();
		Thread.sleep(1000);
		Actions actions = new Actions(driver);
		for (int i = 0; i < 3; i++) {

			int randomIndex2 = randi.nextInt(listofselectedpopulerproducts.size());
			WebElement ele3 = listofselectedpopulerproducts.get(randomIndex2);
			WebElement productcard = ele3.findElement(By.xpath("./ancestor::div[contains(@class,'prd_card')]"));
			actions.moveToElement(productcard).perform();
			// WebElement wishlist1 = driver.findElement(By.cssSelector(" div.wish_icon >
			// svg"));
			try {
				wait = new WebDriverWait(driver, Duration.ofSeconds(5));
				WebElement wishlist1 = productcard.findElement(By.cssSelector("div.wish_icon"));

				if (wishlist1.isDisplayed()) {
					wishlist1.click();
					System.out.println("✅ Wishlist option clicked");
					Thread.sleep(2000);
				}

			} catch (NoSuchElementException e) {
				System.out.println("❌ Wishlist icon not present for this product");
			} catch (TimeoutException e) {
				System.out.println("⏳ Wishlist icon did not appear after hover");
			}
		}
	}

	public void login() throws InterruptedException {
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait1.until(ExpectedConditions.visibilityOf(loginemailaddress));
		loginemailaddress.sendKeys("amit767@yopmail.com");
		wait1.until(ExpectedConditions.visibilityOf(loginpassword));
		loginpassword.sendKeys("Sanyal88@");
		wait1.until(ExpectedConditions.elementToBeClickable(loginbutton));
		loginbutton.click();
		Thread.sleep(1000);
		Assert.assertTrue(driver.getCurrentUrl().contains("/my-account/"), "dashboard not come");
		wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.elementToBeClickable(headerpopulerpeptides));
		headerpopulerpeptides.click();
		Thread.sleep(1000);

	}

	public void checkoutlogin() {
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait1.until(ExpectedConditions.visibilityOf(loginemailaddress));
		loginemailaddress.sendKeys("amit767@yopmail.com");
		wait1.until(ExpectedConditions.visibilityOf(loginpassword));
		loginpassword.sendKeys("Sanyal88@");
		wait1.until(ExpectedConditions.elementToBeClickable(loginbutton));
		loginbutton.click();
	}

	public void checkoutdetails() {
		List<WebElement> fields = driver.findElements(By.cssSelector("input[id^='shipping-']"));

		for (WebElement field : fields) {
			System.out.println(field.getAttribute("id") + " : " + field.getAttribute("value"));
		}
	}

	public void checkoutdetails2() {
		List<WebElement> fields = driver.findElements(By.cssSelector("input[id^='billing']"));

		for (WebElement field : fields) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", field);
			System.out.println(field.getAttribute("id") + " : " + field.getAttribute("value"));
		}
	}

	public void clickplaceorder() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofMinutes(4));
		js.executeScript("arguments[0].scrollIntoView(true);", placeorder);
		js.executeScript("arguments[0].click();", placeorder);
		//wait.until(ExpectedConditions.elementToBeClickable(placeorder)).click();
		wait.until(ExpectedConditions.urlContains("/checkout/order-received/"));
		
		//placeorder.click();

	}

	public void gotowishlist() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(headerwishlistsection));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", headerwishlistsection);
		Thread.sleep(1000);
		js.executeScript("arguments[0].click();", headerwishlistsection);
		Thread.sleep(2000);

	}

	public void scrollwishlistdrawer() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		wait.until(ExpectedConditions.visibilityOfAllElements(listofcatitems));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// int productsToMove = Math.min(3, listofcatitems.size());

		for (int i = 0; i < listofcatitems.size(); i++) {
			WebElement product = listofcatitems.get(i);
			String Addedwishlistproduct = product.getText().trim();
			System.out.println("Added product in the wishlist :----- " + Addedwishlistproduct);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", product);
			Thread.sleep(500);

			WebElement price = incartpageitemprice.get(i);
			String productPrice = price.getText().replace("\n", "").replaceAll("\\s+", "").trim();
			System.out.println("Wishlist cart item price :-------- " + productPrice);
			WebElement quantity = incartpageitquantity.get(i);
			String cartquantity = quantity.getDomAttribute("value");
			System.out.println("Total quantity added to the wishlist :------ " + cartquantity);

			Thread.sleep(1000);
		}

	}

	public void movetoelementintocart() throws InterruptedException {

		// int productsToMove = Math.min(2, listofcatitems.size());
		// int productsToMove = 5;

		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (int i = 0; i < listofcatitems.size(); i++) {
			System.out.println(" total number of wishlist items are :-" + listofcatitems.size());
			List<WebElement> wishlistItems = listofcatitems;
			List<WebElement> moveToCartBtns = movetocartbutton;
			if (wishlistItems.isEmpty()) {
				break;
			}
			WebElement product = wishlistItems.get(0);
			String addedWishlistProduct = product.getText().trim();

			System.out.println("🛒 Product moved to cart from wishlist: " + addedWishlistProduct);

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", product);

			Thread.sleep(800);

			WebElement moveToCart = moveToCartBtns.get(0);
			js.executeScript("arguments[0].click();", moveToCart);

			Thread.sleep(1000);
			/*
			 * WebElement product = listofcatitems.get(i); String Addedwishlistproduct =
			 * product.getText().trim();
			 * System.out.println(" product move to cart from the wishlist :----- " +
			 * Addedwishlistproduct);
			 * js.executeScript("arguments[0].scrollIntoView({block:'center'});", product);
			 * Thread.sleep(1000); WebElement movetocart = movetocartbutton.get(i);
			 * js.executeScript("arguments[0].click();", movetocart); //movetocart.click();
			 * Thread.sleep(1000);
			 */

		}

	}

	public void closedrawer() throws InterruptedException {
		Thread.sleep(1000);
		wait = new WebDriverWait(driver, Duration.ofMinutes(1));
		wait.until(ExpectedConditions.elementToBeClickable(closebutton));
		closebutton.click();
	}
}
