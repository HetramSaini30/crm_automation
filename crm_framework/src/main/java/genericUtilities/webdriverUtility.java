package genericUtilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v136.page.model.FileHandler;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webdriverUtility {
	
	public class WebDriverUtility<DateTimeFormatter> {

		WebDriver driver;
		Actions act;
		WebDriverWait wait;

		public WebDriverUtility(WebDriver driver) {
			this.driver = driver;
			this.act = new Actions(driver);
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		}


	
		public void select(WebElement element, int index) {
			Select sel = new Select(element);
			sel.selectByIndex(index);}
			
			public void select(WebElement element, String value) {
				Select sel = new Select(element);
				sel.selectByValue(value);
			}
			public void select(String visibleText, WebElement element) {
				Select sel = new Select(element);
				sel.selectByVisibleText(visibleText);
			}
			//public void waitAndClick(WebElement element) {
			//	waitForElementClickable(element);
			//.click();
			}
			public void clearAndSendKeys(WebElement element, String text) {
				element.clear();
				element.sendKeys(text);
			}
			public void pressEnter(WebElement element) {
				element.sendKeys(Keys.ENTER);
			}
			public void pressEscape(WebElement element) {
				element.sendKeys(Keys.ESCAPE);
			}

			public void pressTab(WebElement element) {
				element.sendKeys(Keys.TAB);
			}
			
			public void pressCtrlA(WebElement element) {
				element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			}
			public void pressCtrlC(WebElement element) {
				element.sendKeys(Keys.chord(Keys.CONTROL, "c"));
			}
			
			public void pressCtrlV(WebElement element) {
				element.sendKeys(Keys.chord(Keys.CONTROL, "v"));
			}

			public void takeScreenshot(String screenshotName) throws IOException {
		//		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				File dest = new File("./screenshots/" + screenshotName + ".png");
		//		FileHandler.copy(src, dest);
			}
		//	public void takeScreenshotWithTimestamp(String baseName) throws IOException {
	//			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HHmmss_ddMMyyyy");
	//
		// ===== Alert H
			
			//public void takeScreenshotWithTimestamp(String baseName) throws IOException {
	//			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HHmmss_ddMMyyyy");
	////
			





	}

	


