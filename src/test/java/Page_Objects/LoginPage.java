package Page_Objects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
public static WebDriver driver;
public LoginPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

@FindBy(xpath="//input[@name='user-name']")WebElement username;
@FindBy(xpath="//input[@name='password']")WebElement password;
@FindBy(xpath="//input[@type='submit']")WebElement Login_Button;
@FindBy(xpath="//div[@id='login_credentials']")WebElement UId;
@FindBy(xpath="//div[@class='login_password']")WebElement pswd;
@FindBy(xpath="//div[number(translate(normalize-space(string(.)), '$', '')) < 10.00]//following-sibling::button")List<WebElement> AddtoCartBtns;
@FindBy(xpath="//a[@class='shopping_cart_link']")WebElement cartBtn;
@FindBy(xpath="//button[text()='Checkout']")WebElement CheckoutBtn;
@FindBy(xpath="//input[@id='first-name']")WebElement FirstName;
@FindBy(xpath="//input[@id='last-name']")WebElement LastName;
@FindBy(xpath="//input[@id='postal-code']")WebElement PostalCode;
@FindBy(xpath="//input[@id='continue']")WebElement ContinueBtn;
@FindBy(xpath="//button[text()='Finish']")WebElement FinishBtn;


public void Login_SauceLabs() throws InterruptedException {
	Thread.sleep(1500);
	String[] UserIDs=UId.getText().split("\n");
	String Pword=pswd.getText();
	System.out.println(Pword);
	JavascriptExecutor js=(JavascriptExecutor)driver;
	username.sendKeys(UserIDs[1]);
	Thread.sleep(1500);
//	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//	wait.until(ExpectedConditions.visibilityOf(password));
//	wait.until(ExpectedConditions.elementToBeClickable(password));
//	password.clear();
	System.out.println("Displayed: " + password.isDisplayed());
	System.out.println("Enabled: " + password.isEnabled());
	System.out.println("Location: " + password.getLocation());
	System.out.println("Size: " + password.getSize());
	System.out.println("Value attribute: " + password.getAttribute("value"));
	System.out.println(Pword);
	password.sendKeys(Pword);
	Login_Button.click();
	Thread.sleep(5000);
	
}

public void clickAddtoCartBtns() throws InterruptedException {
	for (WebElement item : AddtoCartBtns) {
		item.click();
		Thread.sleep(1000);
	}
}
public void clickShoppingCartBtn() throws InterruptedException {
	cartBtn.click();
	Thread.sleep(2000);
}

public void clickCheckoutBtn() throws InterruptedException {
	CheckoutBtn.click();
	Thread.sleep(2000);
}

public void EnterDetails() throws InterruptedException {
	FirstName.sendKeys("Sandeep");
	Thread.sleep(1500);
	LastName.sendKeys("Sriramineni");
	Thread.sleep(1500);
	PostalCode.sendKeys("521137");
	Thread.sleep(1500);
	ContinueBtn.click();
}

public void ClickFinishBtn() throws InterruptedException {
	FinishBtn.click();
	Thread.sleep(3000);
}
}
