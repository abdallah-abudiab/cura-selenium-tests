package day05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dragdrop {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://jqueryui.com/droppable/");
		 driver.switchTo().frame(0);

WebElement draggable = driver.findElement(By.id("draggable"));
WebElement droppable = driver.findElement(By.id("droppable"));
//الكيبورد والماوس drag drop رح نستخدم اشي اسمو action 
//الاكشن ما بيشتغل الا اذا نهيتو ب دوت بيرفورمز 
Actions builder=new Actions(driver);

builder.dragAndDrop(draggable, droppable).perform();
	}

}
