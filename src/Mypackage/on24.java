package Mypackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class on24 {

		public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
    driver.get("https://wccqa.on24.com/webcast/login");
    
    driver.findElement(By.xpath("//input[@id='username']")).sendKeys("qauser001");
    driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password1");
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    System.out.println("submit");
    Thread.sleep(200);
    
    
    
    
    
	}

}
