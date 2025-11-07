package TestCases;

import java.io.IOException;

import org.testng.annotations.Test;

import Base.BaseClass;
import Page_Objects.LoginPage;

public class Checkout extends BaseClass{
@Test
	public void Login() throws InterruptedException, IOException {
		LoginPage lp=new LoginPage(driver);
		lp.Login_SauceLabs();
		lp.clickAddtoCartBtns();
		lp.clickShoppingCartBtn();
		lp.clickCheckoutBtn();
		lp.EnterDetails();
		lp.ClickFinishBtn();
		ScreenShot();
		
	}
}
