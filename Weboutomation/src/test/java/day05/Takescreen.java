package day05;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Takescreen {

	public static void main(String[] args) throws IOException {
		WebDriverManager.chromedriver().setup();
		 ChromeDriver driver=new ChromeDriver();
		 driver.manage().window().maximize(); 
		 driver.navigate().to("https://katalon-demo-cura.herokuapp.com/");
		 //بهاي الجملة طباعة يلي تحت
		 File src = driver.getScreenshotAs(OutputType.FILE);
		 File des = new File("./images/1.png");
		 FileUtils.copyFile(src, des);

	}

}
