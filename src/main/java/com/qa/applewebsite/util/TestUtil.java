package com.qa.applewebsite.util;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.qa.applewebsite.base.TestBase;

public class TestUtil extends TestBase {

	public static long PAGE_LOAD_TIMEOUT = 20;
	public static long IMPLICIT_WAIT = 20;

//Generic Select	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

//	public static void doSelectByVisibleText(By locator, String value) {
//		Select select = new Select(getElement(locator));
//		select.deselectByVisibleText(value);
//	}

//Generic Hover (Mouse hover)
	public static void MoveToElement(WebElement locator) {
		Actions action = new Actions(driver);
		action.moveToElement(locator).perform();
	}

}
