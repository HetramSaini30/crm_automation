package organization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class script1 {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver =new ChromeDriver();
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("http://localhost:8888/index.php?action=index&module=Home");
			driver.findElement(By.xpath("//*[@id=\"form\"]/div/div[2]/input")).sendKeys("admin");
			driver.findElement(By.xpath("//*[@id=\"form\"]/div/div[4]/input")).sendKeys("manager");
			driver.findElement(By.id("submitButton")).click();
			driver.findElement(By.xpath("/html/body/table[2]/tbody/tr/td[2]/table/tbody/tr/td[6]/a")).click();
			driver.findElement(By.xpath("/html/body/table[3]/tbody/tr[2]/td[2]/table/tbody/tr/td[2]/table/tbody/tr/td/table/tbody/tr/td[1]/a/img")
			).click();
			
			driver.findElement(By.name("accountname")).sendKeys("qspider");
			driver.findElement(By.name("button")).click();
			Thread.sleep(3000);
			driver.quit();


	}

}
