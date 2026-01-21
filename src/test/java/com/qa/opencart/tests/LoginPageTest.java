package com.qa.opencart.tests;

/*
 * Tasks: test login page navigation by verifying title,
 * test forgot password link exist or not
 * test whether user successfully logs in by verifying logout link
 */

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends BaseTest {
	
	@Test(priority = 1)
	public void loginPageNavigationTest() {
		
		loginPage = homePage.navigateToLoginPage();
		String actualLoginPageTitle = loginPage.getLoginPageTitle();
		System.out.println("Login Page Title: " +actualLoginPageTitle);
		Assert.assertEquals(actualLoginPageTitle, AppConstants.LOGIN_PAGE_TITLE);
	}
	
	@Test(priority = 2)
	public void forgotPasswordLinkExistTest() {
		
		Assert.assertTrue(loginPage.isForgotPasswordLinkExist());
	}
	
	@Test(priority = 3)
	public void appLoginTest() {
		
		Assert.assertTrue(loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim()));
	}
}
