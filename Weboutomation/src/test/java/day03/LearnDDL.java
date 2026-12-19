package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnDDL {

	public static void main(String[] args) {
		// بدنا نتعلم نكتب ال drop down list singlee		
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		 WebElement course  = driver.findElement(By.id("course"));
		 Select dd=new Select(course);
		 
		// dd.selectByIndex(1);
		// dd.selectByVisibleText("Java");
		//dd.selectByValue("java");
//multi ddl
		 WebElement ide = driver.findElement(By.id("ide"));
		 Select dd2=new Select(ide);
		 dd2.selectByIndex(1);
		 dd2.selectByIndex(2);
		 dd2.selectByIndex(3);
		 dd2.deselectByIndex(1);
		 dd2.deselectAll();
	}

}
