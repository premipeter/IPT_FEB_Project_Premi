package com.base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class {

	public static WebDriver driver;

	// Launching Browser

	protected static void launchBrowser(String browserName) {

		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();

			} else if (browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}

		} catch (Exception e) {
			Assert.fail("Error occure during Launching browser");
		}
		driver.manage().window().maximize();
	}

	// Launch URL

	protected static void launchURL(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
			Assert.fail("Error occure during launch URL");
		}
	}

	// Browser Terminate
	protected static void browserTerminate() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("Error occure during browser terminate");
		}
	}

	// Close Tab

	protected static void browserClose() {
		try {
			driver.close();
		} catch (Exception e) {
			Assert.fail("Error occure during browser close");
		}
	}

	// Click

	protected static void click(WebElement ele) {
		try {
			ele.click();
		} catch (Exception e) {
			Assert.fail("Error occure during click");
		}
	}

	// Pass Input (Sendkeys)
	protected static void passInput(WebElement ele, String input) {
		try {
			ele.sendKeys(input);
		} catch (Exception e) {
			Assert.fail("Error occure during sendkeys");
		}
	}

	// Get Text

	protected static void getText(WebElement element) {
		try {
			String text = element.getText();
			System.out.println("Get Text : "  + text);
		} catch (Exception e) {
			Assert.fail("Error occure during get text");
		}
	}

	// Navigate Back/Forward/Refresh

	protected static void navigate(String input) {
		try {
			if (input.equalsIgnoreCase("back")) {
				driver.navigate().back();
			} else if (input.equalsIgnoreCase("forward")) {
				driver.navigate().forward();
			} else if (input.equalsIgnoreCase("refresh")) {
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			Assert.fail("Error occure during navigate (back/forward/refresh)");
		}
	}

	// Navigate To
	protected static void navigateTo(String url) {
		try {
			driver.navigate().to(url);
		} catch (Exception e) {
			Assert.fail("Error occure during Navigate to next URL");
		}
	}

	// Get Title
	protected static void getTitle() {
		try {
			String currentTitle = driver.getTitle();
			System.out.println("Title of the Page : " + currentTitle);
		} catch (Exception e) {
			Assert.fail("Error occure during GetTitle");
		}
	}

	// Get Current URL
	protected static void getCurrentURL() {
		try {
			String currentURL = driver.getCurrentUrl();
			System.out.println("Current URL : " + currentURL);
		} catch (Exception e) {
			Assert.fail("Error occure during Get current URL");
		}
	}

	// Actions (Move to element/Double click/right click)
	protected static void actions(WebElement ele, String input) {
		try {
			Actions act = new Actions(driver);
			if (input.equalsIgnoreCase("movetoElement")) {
				act.moveToElement(ele).perform();
			} else if (input.equalsIgnoreCase("rightclick")) {
				act.contextClick(ele).perform();
			} else if (input.equalsIgnoreCase("doubleclick")) {
				act.doubleClick(ele).perform();
			}
		} catch (Exception e) {
			Assert.fail("Error occure during Actions Class");
		}
	}

	// Actions (Drag and drop)
	protected static void actionsDragAndDrop(WebElement source, WebElement destini) {
		try {
			Actions act = new Actions(driver);
			act.dragAndDrop(source, destini);
		} catch (Exception e) {
			Assert.fail("Error occure during Drag and drop in Actions class");
		}
	}

	// Window Handle

	protected static void windowHandle() {
		try {
			String parWindow = driver.getWindowHandle();
			driver.switchTo().window(parWindow);
			System.out.println("par window id : " + parWindow);
		} catch (Exception e) {
			Assert.fail("Error occure during Window Handle");
		}
	}

	// Window Handles
	protected static void windowHandles(int num) {
		try {
			List<String> allWindow = new ArrayList(driver.getWindowHandles());
			driver.switchTo().window(allWindow.get(num));
		} catch (Exception e) {
			Assert.fail("Error occure during Window Handles");
		}
	}

	// Alert(Simple/Confirm)
	protected static void alertAcceptDismiss(String val) {
		Alert a = driver.switchTo().alert();
		try {
			if (val.equalsIgnoreCase("accept")) {
				a.accept();
			} else if (val.equalsIgnoreCase("dismiss")) {
				a.dismiss();
			}
		} catch (Exception e) {
			Assert.fail("Error occure during alert");
		}
	}

	// Alert(Prompt)
	protected static void alertPrompt(String input, String val) {
		Alert a = driver.switchTo().alert();
		try {
			a.sendKeys(input);
			if (val.equalsIgnoreCase("ok")) {
				a.accept();
			} else if (val.equalsIgnoreCase("dismiss")) {
				a.dismiss();
			}
		} catch (Exception e) {
			Assert.fail("Error occure during alert");
		}
	}

	// Wait
	/*
	 * protected static void wait(WebElement element) throws InterruptedException {
	 * 
	 * 
	 * WebDriverWait= wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	 * wait.until(ExpectedConditions.elementToBeClickable(element));
	 * 
	 * }
	 */

	

}
