package organization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class script2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost:8888/");
		WebElement username = driver.findElement(By.name("user_name"));
		username.sendKeys("admin");
		WebElement userpassword = driver.findElement(By.name("user_password"));
		userpassword.sendKeys("manager");
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("/html/body/table[3]/tbody/tr[2]/td[2]/table/tbody/tr/td[2]/table/tbody/tr/td/table/tbody/tr/td[1]/a/img"))
		.click();
		
		String organizationname = "qspider_"+(int)(Math.random()*9999);
		WebElement orgname = driver.findElement(By.name("accountname"));
		orgname.sendKeys(organizationname);
		
		WebElement type = driver.findElement(By.name("accounttype"));
		Select seltype = new Select(type);
		seltype.selectByIndex(2);
		String phonenumber = "956784"+(int)(Math.random()*9999);
		WebElement phone = driver.findElement(By.id("phone"));
		phone.sendKeys(phonenumber);
		driver.findElement(By.name("button")).click();
		String getname = driver.findElement(By.id("dtlview_Organization Name")).getText();
		if (getname.equals(organizationname)) {
			System.out.println("organization created succesfully");
		}else {
			System.out.println("organization could not be created successfully");
		}
		WebElement icon = driver.findElement(By.xpath("/html/body/table[1]/tbody/tr/td[3]/table/tbody/tr/td[2]/img"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).build().perform();
		driver.findElement(By.linkText("Sign Out")).click();
			
		Thread.sleep(5000);
		driver.quit();
		   

	}

}
