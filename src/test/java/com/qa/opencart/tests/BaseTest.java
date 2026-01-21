package com.qa.opencart.tests;

/*
 * BaseTest is a TestNG base class that handles common test setup and teardown by initializing Playwright, 
 * loading configuration, creating page objects before tests, and closing the browser after execution.
 */

import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.qa.opencart.factory.PlaywrightFactory;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;

public class BaseTest {

	protected PlaywrightFactory pf;
	protected Page page;
	protected HomePage homePage;
	protected LoginPage loginPage;
	protected Properties prop;
	
	@BeforeTest
	public void setUp() {
		pf = new PlaywrightFactory();
		prop = pf.initProperties();
		page = pf.initBrowser(prop);
		homePage = new HomePage(page);
	}
	
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}
}
