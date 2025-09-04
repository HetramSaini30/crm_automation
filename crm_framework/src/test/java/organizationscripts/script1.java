package organizationscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class script1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost:8888/");
		WebElement usernsme = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));
		usernsme.sendKeys("admin");
		password.sendKeys("manager");
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		String org = "qspider_"+(int)(Math.random()*9999);
		WebElement orgname = driver.findElement(By.name("accountname"));
		orgname.sendKeys(org);
		WebElement website = driver.findElement(By.className("detailedViewTextBox"));
		website.sendKeys("qspider123");
		//WebElement ticker = driver.findElement(By.xpath("//*[@id=\"tickersymbol\"]"));
		//ticker.sendKeys("$");
		driver.findElement(By.name("employees")).sendKeys("5");
		driver.findElement(By.id("email2")).sendKeys("Rohankumar@gmail.com");
		WebElement industry = driver.findElement(By.name("industry"));
		Select sel = new Select(industry);
		sel.selectByIndex(3);
		WebElement type = driver.findElement(By.name("accounttype"));
		Select seltype = new Select(type);
		seltype.selectByIndex(4);
		driver.findElement(By.name("emailoptout")).click();
		Thread.sleep(2000);
		driver.quit();
		

	}

}
