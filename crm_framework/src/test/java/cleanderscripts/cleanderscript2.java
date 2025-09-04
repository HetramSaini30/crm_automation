package cleanderscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class cleanderscript2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost:8888/");
		WebElement usernsme = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));
		usernsme.sendKeys("admin");
		password.sendKeys("manager");
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Calendar")).click();
		WebElement simble = driver.findElement(By.xpath("//*[@id=\"create_2025-08-2508am\"]/img"));
		Actions act = new Actions(driver);
		act.moveToElement(simble).click().perform();
		String metiingname ="qspidermetting"+(int)(Math.random())*9999;
		driver.findElement(By.name("subject")).sendKeys(metiingname );
		driver.findElement(By.name("description")).sendKeys("metting of qspider");
		driver.findElement(By.name("location")).sendKeys("near by sector 15 metro station");
		driver.findElement(By.name("visibility")).click();
		driver.findElement(By.xpath("//*[@id=\"jscal_trigger_date_start\"]")).click();
		driver.findElement(By.name("dvtContentSpace")).click();
		driver.findElement(By.name("sendnotification")).click();
		
		driver.findElement(By.name("eventsave")).click();
		WebElement clendor = driver.findElement(By.id("jscal_trigger_due_date"));
		clendor.clear();
		clendor.sendKeys("2025-06-23");
		

	}

}
