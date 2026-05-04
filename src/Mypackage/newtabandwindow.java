package Mypackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class newtabandwindow {



		public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
		
		
		driver.get("https://www.google.com/");
        System.out.println("frist page" + driver.getTitle());
          
        
        //open new tab
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.facebook.com/");
        System.out.println("second tan" + driver.getTitle());
        
        
        //get window handle
        Set <String> windowHandles = driver.getWindowHandles();
        List <String> handles = new ArrayList<String>();
        handles.addAll(windowHandles);
        
        driver.close();
        driver.switchTo().window(handles.get(0));
        System.out.println("frist page" + driver.getTitle());
	}

}
