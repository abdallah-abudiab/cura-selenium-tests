package day02;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		//بحدد شو البراوزر يلي بدي اشتغل عليه 
		//obj
		//classname anynameof = new classname();
		
      ChromeDriver driver=new ChromeDriver();
      //way001
    //  driver.get("https://katalon-demo-cura.herokuapp.com/");
      //way02
      driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
     // driver.navigate().back();
      //driver.navigate().forward();
      //driver.navigate().refresh();
      driver.findElement(By.id("btn-make-appointment")).click();
      driver.findElement(By.name("username")).sendKeys("John Doe");
      //عبي الباس واكبس على ال login هاد ال hime work
      driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
      driver.findElement(By.id("btn-login")).click();
      
	}

}
