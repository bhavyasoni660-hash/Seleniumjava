package Mypackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     System.setProperty("Webdriver.chrome.driver","C:\\Users\\ADMIN\\Desktop\\Demo\\Driver\\chromedriver-win64\\driver.exe");
     WebDriver driver = new ChromeDriver();

   driver.get("C:\\Users\\ADMIN\\Desktop\\sampletable.html");
   String text = driver.findElement(By.xpath("//table/tbody/tr[2]/td[2]")).getText();
   System.out.println(text);
   List <WebElement> rowList = driver.findElements(By.xpath("//table/tbody/tr"));
   System.out.println("row:"+ rowList.size());

   List <WebElement> columnList = driver.findElements(By.xpath("//table/tbody/tr[1]/th")); 
   System.out.println("column:"+ columnList.size());

   for (int r=2; r<=rowList.size();r++)
   {
	for (int c=1; c<=columnList.size(); c++)
	{
   String data = driver.findElement(By.xpath("//table/tbody/tr["+r+"]/td["+c+"]")).getText();
    System.out.println(data);

	}

}



}
	}