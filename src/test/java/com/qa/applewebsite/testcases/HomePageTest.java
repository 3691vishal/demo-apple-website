package com.qa.applewebsite.testcases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.applewebsite.base.*;
import com.qa.applewebsite.pages.*;

public class HomePageTest extends TestBase {

	HomePage homePage;

	public HomePageTest() {
		super();
	};

	@BeforeMethod
	public void setup() {
		initialization();
		homePage = new HomePage();

	}

	@Test(priority = 1)
	public void TC_homePageTitleCheck() {
		String Actualtitle = homePage.validateHomePageTitle();
		String ExpectedTitle = "Apple (Ireland)";
		Assert.assertEquals(Actualtitle, ExpectedTitle);
	}

	@Test(priority = 2)
	public void TC_homePageLogoCheck() {
		boolean LogoStatus = homePage.validateHomePageLogo();
		Assert.assertTrue(LogoStatus);
	}

	@Test(priority = 3)
	public void PageDownScrollAndWait() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		try {
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", homePage.scrollAndViewpdf());
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Test(priority = 4)

	public void HoverOverNavigationLinks() throws InterruptedException {
		homePage.MoveBetweenGlobalLinks();
	}

	@AfterMethod
	public void tearDown() {

		driver.quit();
	}

}
