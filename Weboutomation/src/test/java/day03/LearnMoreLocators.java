package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnMoreLocators {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		 //هدول ال4 ثابتين الجمل 
		 
		 
		// driver.findElement(By.linkText("info@katalon.com")).click();\
		 
		 
		//هاي مشان يروح يشوف كبسة اللينك شغالة وبتجيبها عن طريق a href
		 
		// driver.findElement(By.partialLinkText("info@")).click();
		
		 // لهاي بتاخدها لما بدك تاخد جزء منو وبتعمل نفس يلي فوقها بس ممكن يكزن في ارقام وما بزبط تاخد الارقام لانها متغيره منستخدم هاي
		 driver.findElement(By.id("btn-make-appointment")).click();
		 String Title = driver.findElement(By.tagName("h2")).getText();	
         System.out.println(Title);
         //driver.quit();نفس الشغل بغلق
         driver.close();
	}

}
