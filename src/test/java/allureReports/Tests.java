package allureReports;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
 
public class Tests {
	
	public WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		 
		driver.get("https://www.nopcommerce.com/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1,description="Verify logo presence in homepage")
	@Description("Verify logo presence in homepage")
	@Epic("E001")
	@Feature("Feature1: Logo")
	@Story("Story name: Logo Presence")
	@Step("Verify logo presence")
	@Severity(SeverityLevel.MINOR)
	public void logoPresence() {
		  boolean disstatus= driver.findElement(By.cssSelector(".desktop-logo")).isDisplayed();
		  Assert.assertEquals(disstatus, true);
		
	}
	
	@Test(priority=2)
	@Description("Verify Hover in home page and Login test")
	@Epic("E001")
	@Feature("Feature2: Login test")
	@Story("Story: Valid hove and login")
	@Step("Verify hover and login")
	@Severity(SeverityLevel.BLOCKER)
	public void loginTest() throws InterruptedException {
		WebElement icon= driver.findElement(By.cssSelector(".user-actions-ico"));
		Actions a=new Actions(driver);
		a.moveToElement(icon).perform();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Log in.")).click();
	}
	
	@Test(priority=3)
	@Description("Verify skipped test")
	@Epic("E001")
	@Feature("Feature3: Skip test")
	@Story("Story: SKIPPED US")
	@Step("Verify skip")
	@Severity(SeverityLevel.NORMAL)
	public void registrationTest() {
		throw new SkipException("Skipping this test");
	}
	
	@AfterClass
	public void tearDown() {
        driver.close();
	}
}


 