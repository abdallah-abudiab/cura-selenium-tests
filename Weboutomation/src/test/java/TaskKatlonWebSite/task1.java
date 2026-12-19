package TaskKatlonWebSite;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

public class task1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		driver.findElement(By.id("btn-make-appointment")).click();
		driver.findElement(By.id("txt-username")).sendKeys("John Doe");
		driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.id("btn-login")).click();
		String title = driver.findElement(By.tagName("h2")).getText();
		System.out.println(title);
		Select facility = new Select(driver.findElement(By.id("combo_facility")));
		facility.selectByVisibleText("Tokyo CURA Healthcare Center");
		driver.findElement(By.id("chk_hospotal_readmission")).click();
		driver.findElement(By.id("radio_program_none")).click();
		driver.findElement(By.id("txt_visit_date")).sendKeys("8/8/2026");
		driver.findElement(By.id("txt_comment")).sendKeys("SOFTWARE");
		driver.findElement(By.id("btn-book-appointment")).click();
		
	}


}
