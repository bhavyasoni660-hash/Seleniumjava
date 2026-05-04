package Mypackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practics {

			public static void main(String[] args) throws InterruptedException {
				
				WebDriver driver = new ChromeDriver();
				driver.navigate().to("https://wccqa.on24.com/webcast/login");
				System.out.println(driver.getTitle());
		
		
	}

}
