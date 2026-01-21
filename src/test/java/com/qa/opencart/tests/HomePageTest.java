package com.qa.opencart.tests;

/*
 * HomePageTest is a TestNG class that validates the Home page behavior by asserting the page title, 
 * URL, and search functionality using data-driven testing, while reusing setup from BaseTest.
 */

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.constants.AppConstants;

public class HomePageTest extends BaseTest {
	
	@Test
	public void homePageTitleTest() {
		
		String actualPageTitle = homePage.getHomePageTitle();
		Assert.assertEquals(actualPageTitle, AppConstants.HOME_PAGE_TITLE);
	}
	
	@Test
	public void homePageURLTest() {
		
		String actualPageURL= homePage.getHomepageURL();
		Assert.assertEquals(actualPageURL, prop.getProperty("url"));
	}
	
	@DataProvider(name = "enterProductData")
	public Object[][] provideProductData() {
		
		Object[][] product = new Object[3][1];
		product[0][0] = "Macbook";
		product[1][0] = "iMac";
		product[2][0] = "Samsung";
		
		return product;
	}
	
	@Test(dataProvider = "enterProductData")
	public void searchTest(String productName) {
		
		String actualSearchHeader = homePage.doSearchOperation(productName);
		Assert.assertEquals(actualSearchHeader, "Search - " +productName);
	}
	
	
}
