package com.qa.opencart.pages;

/*
 * HomePage is a Page Object class that represents the Home Page of your application in the Playwright
 * automation framework.
 * It stores the locators of elements on the Home page and provides methods to interact with them, 
 * so test cases don’t directly deal with UI details.
 * HomePage is a Page Object class that encapsulates the UI elements and user actions of the application’s
 * Home Page, making test cases cleaner, reusable, and easier to maintain.
 */

import com.microsoft.playwright.Page;

public class HomePage {
	
	/*
	Page page;
	
	//1. String Locators - Object Repository
	private String search = "input[name='search']";
	private String searchButton = "div#search input + span button";
	private String searchPageHeading = "div#content h1";
	
	//2. page constructor
	public HomePage(Page page) {
		this.page = page;
	}

	//3. page actions/methods
	public String getHomePageTitle() {
		String pageTitle = page.title();
		System.out.println("Page title is: " +pageTitle);
		return pageTitle;
	}
	
	public String getHomePageURL() {
		String pageURL = page.url();
		System.out.println("Page URL is: " +pageURL);
		return pageURL;
	}
	
	public String doSearch(String productName) {
		page.fill(search, productName);
		page.click(searchButton);
		return page.textContent(searchPageHeading);
	}
	*/
	
	private Page page;
	
	//1. String locators - Object Repository
	private String searchField = "input[name='search']";
	private String searchButton = "div#search input + span button";
	private String searchHeading = "div#content h1";
	private String myAccountLink = "//a[@title='My Account']";
	private String loginBtn = "//a[text()='Login']";
	
	//2. page constructor
	public HomePage (Page page) {
		this.page = page;
	}
	
	//3. page actions/methods
	public String getHomePageTitle() {
		String pageTitle = page.title();
		System.out.println("Page Title is: " +pageTitle);
		return pageTitle;
	}
	
	public String getHomepageURL() {
		String pageURL = page.url();
		System.out.println("Page URL is: " +pageURL);
		return pageURL;
	}
	
	public String doSearchOperation(String productName) {
		page.fill(searchField, productName);
		page.click(searchButton);
		String pageHeading = page.textContent(searchHeading);
		return pageHeading;
	}
	
	public LoginPage navigateToLoginPage() {
		
		page.click(myAccountLink);
		page.waitForLoadState();
		page.click(loginBtn);
		return new LoginPage(page);
		
	}
}
