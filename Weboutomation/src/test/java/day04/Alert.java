package day04;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alert {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
		 //driver.findElement(By.xpath("//button[contains(text(),'Alert')]")).click();
		 //  driver.switchTo().alert().dismiss();
		 //System.out.println(text);
//driver.switchTo().alert().accept();
	//	 driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
		// driver.switchTo().alert().dismiss();
		// driver.findElement(By.xpath("//button[contains(text(),'Prompt')]")).click();
		// driver.switchTo().alert().sendKeys("dsfsf");
		// driver.switchTo().alert().dismiss();
		 
	}

}
