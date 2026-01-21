package com.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

/*
 * PlaywrightFactory centralizes browser initialization by reading configuration from a properties file,
 * launching the required browser, creating a context and page, navigating to the application, and
 * returning the Page object to the tests. 
 */

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {
	/*
	 * Playwright playwright; Browser browser; BrowserContext context; Page page;
	 * 
	 * public Page initBrowser(String browserName) {
	 * 
	 * playwright = Playwright.create(); switch(browserName.toLowerCase()) { case
	 * "chromium": browser = playwright.chromium().launch(new
	 * BrowserType.LaunchOptions().setHeadless(false)); break;
	 * 
	 * case "firefox": browser = playwright.firefox().launch(new
	 * BrowserType.LaunchOptions().setHeadless(false)); break;
	 * 
	 * case "safari": browser = playwright.webkit().launch(new
	 * BrowserType.LaunchOptions().setHeadless(false)); break;
	 * 
	 * case "chrome": browser = playwright.chromium().launch(new
	 * BrowserType.LaunchOptions().setHeadless(false)); break;
	 * 
	 * default: System.out.println("Please pass the correct browser name....");
	 * break; }
	 * 
	 * context = browser.newContext(); page = context.newPage();
	 * page.navigate("https://naveenautomationlabs.com/opencart/");
	 * 
	 * return page;
	 * 
	 * }
	 */

	Playwright playwright;
	Browser browser;
	BrowserContext context;
	Page page;
	FileInputStream fis;
	Properties prop;
	
	private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<Playwright>();
	private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<Browser>();
	private static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<BrowserContext>();
	private static ThreadLocal<Page> tlPage = new ThreadLocal<Page>();
	
	public static Playwright getPlaywright() {
		return tlPlaywright.get();
	}
	
	public static Browser getBrowser() {
		return tlBrowser.get();
	}
	
	public static BrowserContext getBrowserContext() {
		return tlBrowserContext.get();
	}
	
	public static Page getPage() {
		return tlPage.get();
	}
	
	public Page initBrowser(Properties prop) {

		String browserName = prop.getProperty("browser");
		tlPlaywright.set(Playwright.create());
		switch (browserName.toLowerCase()) {
		case "chromium":
		//	browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		    tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;

		case "firefox":
		//	browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
		//	tlBrowser.set(getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			tlBrowser.set(getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;

		case "safari":
		//	browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(getPlaywright().webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;

		case "chrome":
		//	browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
			tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false)));
			break;

		default:
			throw new IllegalArgumentException("Invalid browser name: " + browserName);

		}
        /*
		context = browser.newContext();
		page = context.newPage();
		page.navigate("https://naveenautomationlabs.com/opencart/");
        */
		
		/*
		tlBrowserContext.set(getBrowser().newContext());
		tlPage.set(getBrowserContext().newPage());
		getPage().navigate("https://naveenautomationlabs.com/opencart/");
		return getPage();
		*/
		
		/*
		tlBrowserContext.set(getBrowser().newContext());
		tlPage.set(getBrowserContext().newPage());
		getPage().navigate(prop.getProperty("url").trim());
		return getPage();
		*/
		
		tlBrowserContext.set(getBrowser().newContext());
		tlPage.set(getBrowserContext().newPage());
		getPage().navigate(prop.getProperty("url"));
		System.out.println("Browser Name is: " +browserName);
		
		return getPage();
		
	}

	public Properties initProperties() {

		try {
			fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/Config/Config.properties");
            prop = new Properties();
            prop.load(fis);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return prop;
	}
	
	/*
	 * take screenshot
	 * 
	 */
	public static String takeScreenshot() {
		String path = System.getProperty("user.dir") +"/screenshot/" +System.currentTimeMillis() +".png";
		
		getPage().screenshot(new Page.ScreenshotOptions()
		         .setPath(Paths.get(path))
		         .setFullPage(true));
		return path;
	}
}
