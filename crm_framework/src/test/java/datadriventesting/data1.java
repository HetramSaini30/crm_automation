package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class data1 {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\"
				+ "eclipse-workspace2\\selenium_project\\src\\main\\resources\\hr.properties");
				Properties prop = new Properties();
				prop.load(fis);
				String url = prop.getProperty("url");
				String username = prop.getProperty("un");
				String password = prop.getProperty("pwd");
				String browser = prop.getProperty("bro");
				System.out.println(url);
				System.out.println(username);
				System.out.println(password);
				System.out.println(browser);
				WebDriver driver = null;
				if (browser.equalsIgnoreCase("chrome"))
				if	(browser.equalsIgnoreCase("firefox"))
				{
		            driver = new ChromeDriver();
		        } else {
		            System.out.println("Unsupported browser: " + browser);
		            return;
		        }
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
				driver.get("http://localhost:8888/");
				WebElement usernsme = driver.findElement(By.name("user_name"));
				WebElement password1 = driver.findElement(By.name("user_password"));
				usernsme.sendKeys("un");
				password1.sendKeys("pwd");
				driver.findElement(By.id("submitButton")).click();
				driver.findElement(By.linkText("Calendar")).click();
				//driver.findElement(By.linkText("Week")).click();
				WebElement simble = driver.findElement(By.xpath("//*[@id=\"create_2025-08-2508am\"]/img"));
				Actions act = new Actions(driver);
				act.moveToElement(simble).click().perform();
				String metiingname ="qspidermetting"+(int)(Math.random())*9999;
				driver.findElement(By.name("subject")).sendKeys(metiingname );
				driver.findElement(By.name("description")).sendKeys("metting of qspider");
				driver.findElement(By.name("location")).sendKeys("near by sector 15 metro station");
				WebElement dd1 = driver.findElement(By.xpath("//*[@id=\"starthr\"]"));
				Select dd = new Select(dd1);
				dd.selectByIndex(3);
				WebElement dd9 = driver.findElement(By.id("startmin"));
				Select dd3 =  new Select(dd9);
				dd3.selectByIndex(2);
				WebElement dd5 = driver.findElement(By.name("startfmt"));
				Select dd4 = new Select(dd5);
				dd4.selectByIndex(1);
				driver.findElement(By.xpath("//*[@id=\"addEvent\"]/form/table[3]/tbody/tr/td[2]/input[1]")).click();
				
				driver.findElement(By.name("eventcancel")).click();
				driver.navigate().back();
				WebElement mouse = driver.findElement(By.xpath("/html/body/table[1]/tbody/tr/td[3]/table/tbody/tr/td[2]/img"));
				Actions act1 = new Actions(driver);
				act1.moveToElement(mouse).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				

	}

}
