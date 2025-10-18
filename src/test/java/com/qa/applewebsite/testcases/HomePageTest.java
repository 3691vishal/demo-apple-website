package com.qa.applewebsite.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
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
	
	@Test (priority = 3)
	
	
	@AfterMethod
	public void tearDown() {

		driver.quit();
	}

}
