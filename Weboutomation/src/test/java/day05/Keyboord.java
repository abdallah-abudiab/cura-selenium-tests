package day05;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Keyboord {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://jqueryui.com/selectable");
		 driver.switchTo().frame(0);
		 WebElement items1 = driver.findElement(By.xpath("//li[text()=\"Item 1\"]"));
		 WebElement items2 = driver.findElement(By.xpath("//li[text()=\"Item 2\"]")); 
		 WebElement items3 = driver.findElement(By.xpath("//li[text()=\"Item 3\"]"));
		 WebElement items4 = driver.findElement(By.xpath("//li[text()=\"Item 4\"]"));
		 Actions actions= new Actions(driver);
		 actions.
		 keyDown(Keys.CONTROL)
		 .click(items1)
		 .click(items2)
		 .click(items3)
		 .click(items4)
		 .keyUp(Keys.CONTROL)
		 .perform();
		 
		 

	}

}
