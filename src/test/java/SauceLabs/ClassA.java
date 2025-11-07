package SauceLabs;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;

public class ClassA {
public static WebDriver driver;
@BeforeSuite
public void OpenURL() {
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
@Test(priority=1)
public void login() throws InterruptedException {
	driver.findElement(By.xpath("//input[@name='user-name']")).sendKeys("standard_user");
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys("secret_sauce");
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	Thread.sleep(5000);
}
@Test(priority=2)
public void AddProducts() throws InterruptedException {
	List<WebElement> addToCartBtns = driver.findElements(By.xpath("//div[number(translate(normalize-space(string(.)), '$', '')) < 10.00]//following-sibling::button"));
	for(WebElement item: addToCartBtns) {
		System.out.println(item.getText());
		item.click();
	}
	Thread.sleep(2500);
	driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
	Thread.sleep(1500);
	driver.findElement(By.xpath("//button[text()='Checkout']")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("Sandeep");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("Sriramineni");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("521137");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@id='continue']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[text()='Finish']")).click();
	Thread.sleep(2000);
}
@Test(priority=3)
public void ScreenShot() throws IOException {
	String timestamp=new SimpleDateFormat("yyyy-MM-dd_HH-mm").format(new Date());
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source=ts.getScreenshotAs(OutputType.FILE);
	String dest=System.getProperty("user.dir")+"\\Screenshots\\"+timestamp+"-"+"img1.png";
	FileUtils.copyFile(source,new File(dest));
}
@AfterSuite
public void closeURL() {
	driver.close();
}
}
