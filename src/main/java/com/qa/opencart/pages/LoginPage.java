package com.qa.opencart.pages;

/*
 * Tasks: Get Login Page Title, check whether forgot password link is available or not,
 * check whether logout link displays after successful login
 */

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private Page page;
	
	//1. String locators - stores elements locators (Object Repository)
	private String emailAddress = "input[name='email']";
	private String password = "input#input-password";
	private String forgotPassword = "(//a[text()='Forgotten Password'])[1]";
	private String loginButton = "(//form/div[@class='form-group'])[2]/following-sibling::input[@value='Login']";
	private String logoutBtnLink = "//div[@id='account-account']/descendant::aside/div/child::a[text()='Logout']";
	
	//2. page constructor (to receive page instance)
	public LoginPage(Page page) {
		this.page = page;
	}
	
	//3. page actions/methods
	public String getLoginPageTitle() {
		
		String pageTitle = page.title();
		System.out.println("Login Page Title is: " +pageTitle);
		return pageTitle;
	}
	
	public boolean isForgotPasswordLinkExist() {
		
		Boolean isVisible = page.isVisible(forgotPassword);
		return isVisible;
	}
	
	public boolean doLogin(String username, String userPassword) {
		
		System.out.println("App credentials: " +username +" : " +userPassword);
		page.fill(emailAddress, username);
		page.fill(password, userPassword);
		page.click(loginButton);
		if (page.isVisible(logoutBtnLink)) {
			System.out.println("User is logged in successfully....");
			return true;
		}
		return false;
	}

}
