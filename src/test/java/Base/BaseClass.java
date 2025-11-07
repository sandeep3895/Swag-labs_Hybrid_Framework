package Base;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
public static WebDriver driver;

@BeforeSuite
public void OpenURL() {
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}

@AfterSuite
public void closeURL() {
	driver.close(); 
}
public static void ScreenShot() throws IOException {
	String timestamp=new SimpleDateFormat("yyyy-MM-dd_HH-mm").format(new Date());
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source=ts.getScreenshotAs(OutputType.FILE);
	String dest=System.getProperty("user.dir")+"\\Screenshots\\"+timestamp+"-"+"img6.png";
	FileUtils.copyFile(source,new File(dest));
}
}
