package apachipoi;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class code1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream  fis = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace2\\selenium_project\\src\\main\\resources\\testcommandata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("vtiger");
        WebDriver driver =  new ChromeDriver();
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        String u = sh.getRow(0).getCell(0).getStringCellValue();
        driver.get(u);
        String u1 = sh.getRow(1).getCell(0).getStringCellValue();
        driver.findElement(By.name("user_name")).sendKeys(u1);
        String u2 = sh.getRow(2).getCell(0).getStringCellValue();
        driver.findElement(By.name("user_password")).sendKeys(u2);
        driver.findElement(By.id("submitButton")).click();
        driver.findElement(By.xpath("/html/body/table[2]/tbody/tr/td[2]/table/tbody/tr/td[6]/a"))
        .click();
        driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
        String u3 = sh.getRow(3).getCell(0).getStringCellValue();
        String orgname = (u3)+(int)(Math.random()*9999);
        WebElement orgname1 = driver.findElement(By.name("accountname"));
        orgname1.sendKeys(orgname);
        String u4 = sh.getRow(4).getCell(0).getStringCellValue();
        String phone = (u4+8)+(long)(Math.random()*99999);
        WebElement ph = driver.findElement(By.id("phone"));
        ph.sendKeys(phone);
        String U5 = sh.getRow(5).getCell(0).getStringCellValue();
        driver.findElement(By.name("email1")).sendKeys(U5);
        

	}

}
