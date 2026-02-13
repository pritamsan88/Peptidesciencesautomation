package pageobjectmodel;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepagesearchprooductpom {

	WebDriver driver;
	@FindBy(xpath = "//h2[text()='POPULAR PEPTIDES']")
	WebElement homepage;
	@FindBy(css = " div > div.logo > a")
	WebElement homepagelogo;
	@FindBy(css = " div.prd_card_des > h3 > a")
	List<WebElement> listofelements;
	@FindBy(css = " div.price_wrp > button > img")
	WebElement populerproductaddtocart;
	@FindBy(css = " button.slick-next.slick-arrow")
	WebElement rightarrow;
	@FindBy(css = "div.bottom-nav.d-none.d-lg-block.mt-4 > div > ul > li:nth-child(2) > a")
	WebElement populerpeptides;
	@FindBy(css = "#mCSB_1_container > div > a")
	List<WebElement> listofpopularproductcategories;
	@FindBy(css = "#products-grid>div")
	List<WebElement> listofpopularproductcategoriesresult;
	@FindBy(css = " div.prd_card_img > a")
	List<WebElement> listofselectedpopulerproducts;

	public Homepagesearchprooductpom(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void gotohomepage() throws InterruptedException {
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.elementToBeClickable(homepagelogo));
		js.executeScript("arguments[0].scrollIntoView(true);", homepagelogo);
		homepagelogo.click();
	}

	public void gotopopulerproducts() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", homepage);

		Thread.sleep(1000);

		if (listofelements.isEmpty()) {
			System.out.println("No products found");
			return;
		}
		Actions actions = new Actions(driver);
		Random random = new Random();
		int randomIndex = random.nextInt(listofelements.size());
		System.out.println("Random index of selected product id" + randomIndex);
		if (randomIndex == 4) {
			WebElement arrow = driver.findElement(By.cssSelector("button.slick-next.slick-arrow"));
			arrow.click();
			Thread.sleep(1000);

			WebElement ele = listofelements.get(randomIndex);
			String eletext = ele.getText().trim();
			System.out.println("🎯 Random Product Selected: " + eletext);
			WebElement productCard = ele.findElement(By.xpath("./ancestor::div[contains(@class,'prd_card')]"));
			actions.moveToElement(productCard).perform();
			WebElement addToCart = productCard.findElement(By.cssSelector("div.price_wrp button"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.elementToBeClickable(addToCart));
			js.executeScript("arguments[0].scrollIntoView(true);", addToCart);
			Thread.sleep(1000);
			js.executeScript("arguments[0].click();", addToCart);

			System.out.println("✅ Product added to cart");
			Thread.sleep(1000);
		} else {
			WebElement ele = listofelements.get(randomIndex);
			String eletext = ele.getText().trim();
			System.out.println("🎯 Random Product Selected: " + eletext);
			WebElement productCard = ele.findElement(By.xpath("./ancestor::div[contains(@class,'prd_card')]"));
			actions.moveToElement(productCard).perform();
			WebElement addToCart = productCard.findElement(By.cssSelector("div.price_wrp button"));
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.elementToBeClickable(addToCart));
			js.executeScript("arguments[0].scrollIntoView(true);", addToCart);
			Thread.sleep(1000);
			js.executeScript("arguments[0].click();", addToCart);

			System.out.println("✅ Product added to cart");
			Thread.sleep(1000);
		}

	}

	public void gotopopulerproduct() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
		wait.until(ExpectedConditions.elementToBeClickable(populerpeptides));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", populerpeptides);
		js.executeScript("arguments[0].click();", populerpeptides);
		// populerpeptides.click();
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
		WebElement addToCart = productcard
				.findElement(By.cssSelector("a.secondary_btn.add_to_cart_button.ajax_add_to_cart"));
		wait.until(ExpectedConditions.elementToBeClickable(addToCart));
		js.executeScript("arguments[0].scrollIntoView(true);", addToCart);
		Thread.sleep(500);
		js.executeScript("arguments[0].click();", addToCart);
		Thread.sleep(500);

	}

}
