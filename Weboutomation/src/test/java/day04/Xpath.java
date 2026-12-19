package day04;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Xpath {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		 /* driver.findElement(By.xpath("//a[@id='btn-make-appointment']")).click();
		 driver.findElement(By.xpath("//input[contains(@name,'name')]")).sendKeys("John Doe");
		 driver.findElement(By.xpath("//input[contains(@name,'password')]")).sendKeys("ThisIsNotAPassword");
		 driver.findElement(By.xpath("//button[text()='Login']")).click();*/
		 driver.findElement(By.cssSelector("#btn-make-appointment")).click();

	}

}
