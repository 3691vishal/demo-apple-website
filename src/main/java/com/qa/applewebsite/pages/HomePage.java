package com.qa.applewebsite.pages;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.applewebsite.base.TestBase;
import com.qa.applewebsite.util.TestUtil;

public class HomePage extends TestBase {

	// HomePage homePage = new HomePage();

	// Object repository

//Apple LOGO
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-link-apple']")
	WebElement AppleLogo;

//Store
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-store']")
	WebElement globalnav_Store;

//MAC
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-mac']")
	WebElement globalnav_MAC;

//iPad
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-mac']")
	WebElement globalnav_iPad;

//iPhone
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-iphone']")
	WebElement globalnav_iPhone;

//Watch
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-watch']")
	WebElement globalnav_Watch;

//AirPods
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-airpods']")
	WebElement globalnav_AirPods;

//TV&Home
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-tv-home']")
	WebElement globalnav_TVHome;

//Entertainment
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-entertainment']")
	WebElement globalnav_Entertainment;

//Accessories
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-accessories']")
	WebElement globalnav_Accessories;

//Support
	@FindBy(xpath = "//a[@class='globalnav-link globalnav-submenu-trigger-link globalnav-link-support']")
	WebElement globalnav_Support;

//Limited Offer Ribbon text
	@FindBy(xpath = "//section[@class='homepage-section collection-module' and @data-module-template='ribbon']//span[@class='bts-ribbon-copy']")
	WebElement LimitedOfferRibbon;

//Footer FindStore link
	@FindBy(xpath = "//a[text()='find a retailer']")
	WebElement FooterLinkFindStore;

//Footer PhoneNo link
	@FindBy(xpath = "//a[text()='1800 92 38 98']")
	WebElement FooterPhoneNo;

//iPhone 17Pro pdf popup
	@FindBy(xpath = "//button[@class='energy-flag-cta' and @aria-label='Energy class, iPhone 17 Pro, class A, A to G scale, learn more']")
	WebElement iPhone17ProPDFViewButton;

//iPhone AIR pdf popup
	@FindBy(xpath = "//button[@class='energy-flag-cta' and @aria-label='Energy class, iPhone Air, class A, A to G scale, learn more']']")
	WebElement iPhoneAIRPDFViewButton;

//iPad Pro11 pdf popup
	@FindBy(xpath = "//button[@class='energy-flag-cta' and @aria-label='Energy class, iPhone Air, class A, A to G scale, learn more']")
	WebElement iPadPro11PDFViewButton;

//iPad AIR11 pdf popup
	@FindBy(xpath = "//button[@class='energy-flag-cta' and @aria-label='Energy class, 11-inch iPad Pro M5 Wi-Fi, class G, A to G scale, learn more']")
	WebElement iPadAIR11PDFViewButton;

	public HomePage() {
		PageFactory.initElements(driver, this); // this keyword will means current class object
	}

	/* Actions - Methods */
	public String validateHomePageTitle() {
		return driver.getTitle();
	}

	public WebElement scrollAndViewpdf() {
		return iPhone17ProPDFViewButton;
	}

	public boolean validateHomePageLogo() {
		return AppleLogo.isDisplayed();
	}

//pdf buttons
	public WebElement validateiPhone17ProPDFViewButton() {
		return iPhone17ProPDFViewButton;
	}

	public WebElement validateiPhoneAIRPDFViewButton() {
		return iPhoneAIRPDFViewButton;
	}

	public WebElement validateiPadPro11PDFViewButton() {
		return iPadPro11PDFViewButton;
	}

	public WebElement validateiPadAIR11PDFViewButton() {
		return iPadAIR11PDFViewButton;
	}

//Footer links
	public String validateLimitedRibbon() {
		return LimitedOfferRibbon.getText();
	}

	public void validateLimitedRibbonFlow() {
		LimitedOfferRibbon.click();
	}

	public String validateFooterPhoneNo() {
		return FooterPhoneNo.getText();
	}

	public void MoveBetweenGlobalLinks() throws InterruptedException {

		List<WebElement> navLinks = Arrays.asList(globalnav_Store, globalnav_MAC, globalnav_iPhone, globalnav_TVHome,
				globalnav_Watch, globalnav_Support);

		for (WebElement link : navLinks) {
			TestUtil.MoveToElement(link);
			Thread.sleep(2000);
		}
	}

}
