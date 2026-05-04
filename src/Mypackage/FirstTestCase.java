package Mypackage;
import org.openqa.selenium.WebDriver;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class FirstTestCase {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //driver.navigate().to("https://wccqa.on24.com/webcast/login/");	
        driver.get("https://wccqa.on24.com/webcast/login/");
               
        //Topic 2
        
        //For print the page title        
        String title = driver.getTitle();
        System.out.println("Page Title :"+ title);
        
        //For print the page URL
        System.out.println("URL :"+ driver.getCurrentUrl());
        
        //For print pagesource
        String pagesource = driver.getPageSource();
        System.out.println("Pagesources :"+ pagesource);
        
        //
        
        //For Maximize the window
        driver.manage().window().maximize();
        //For wait to search element
        Thread.sleep(20000);
        
        //3,4
        
      //For find the element and enter value and click on it
        driver.findElement(By.id("username")).sendKeys("raviloginpps2");
        driver.findElement(By.cssSelector("input#password")).sendKeys("Password91");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
        //5
        
        //lecture Xpath methods 1. Absolute 2. Relative 3. Single attribute 4. Multiple attribute 
        //5. AND 6. OR 7. Contains 8. Starts_with 9. text() 10. position() 11. Last()
        
        //Relative xpath
         driver.findElement(By.xpath("//button[@type='submit']")).click();
        
        //Single attribute
         driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("Password");
        
        //Multiple attribute
         driver.findElement(By.xpath("//input[@id='Password'][@name='Password']")).sendKeys("Password");
        driver.findElement(By.xpath("//*[@id='Password'][@name='Password']")).sendKeys("Password");
        
        //AND & OR xpath
        driver.findElement(By.xpath("//input[@id='Password' and @name='Password']")).sendKeys("Password");
      driver.findElement(By.xpath("//input[@id='Password' or @name='Password']")).sendKeys("Password");
        
        //Contains method when partial text change then using this method
        driver.findElement(By.xpath("//input[contains(@id,'Password')]")).sendKeys("Password");
        
        //Start with method when initial text same but aage ka text change ho raha he 
        driver.findElement(By.xpath("//input[Starts-With(@id,'Password')]")).sendKeys("Password");
        
        //text method it help to use text of webelement 
        driver.findElement(By.xpath("//input[text()'field name ']")).sendKeys("Password");
        
        //Position method when using 2nd field of present like we have first name middle name and last name field and we want to enter text in middle name fieds so we use position method
       driver.findElement(By.xpath("//input[@type='text'][position()='2']")).sendKeys("Password");
        
      //Last method when using last field of perent like we have first name middle name and last name field and we want to enter text in last name fieds so we use Last method because last name field is last field
      driver.findElement(By.xpath("//input[@type='text'][last()]")).sendKeys("Password");
        
        
        //6
        
        // How to handle dropdown
        //Dropdown haldle with two method 1. select tag and 2. now we are using select tag 
        //When we using select tag for select tag dropdown
        //selectByVisibleText()
        //deselectByVisibleText()
        //selectByvalue()
        //deselectByValue()
        //selectByindex()
        //deselectByindex()
        //deselectByAll()
        //To check dropdown is multiple
        //isMultiple()
        //to get options from dropdown (print all dropdown so use this method)
        //getOptions()
        
       WebElement element =driver.findElement(By.id("input-country"));
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText("india");
        dropdown.selectByValue("05");
        //Index method me first element ki value zero hoti he 
        dropdown.selectByIndex("0");
        
        //Is multiple method
        if(dropdown.isMultiple())
        {
        System.out.println("Dropdown is multiple");
        }
        else
        {
        System.out.println("Dropdown is not multiple");
        	
        }
        
        
        //Getoption method
        // for print all dropdown option
        List <WebElement> alldropdownoptions =dropdown.getOptions();
      //For print size or dropdown element
        System.out.println("Total options:"+ alldropdownoptions.size());
        for(WebElement el :alldropdownoptions)
        {
        System.out.println(el.getText());
        }
        
        
        
        
        
        
        //7
        
        //For print all hyperlink on webpage 
        List <WebElement> linkElement = driver.findElements(By.tagName("a"));
        System.out.println("Total links on webpage:" + linkElement.size());
        // this loop using for print all url which is available on the page 
        for(WebElement el:linkElement)
        {
        	System.out.println(el.getText());
        }
        
       
        
        
        
        
        //8
        // How to find broken link/dead links
       // List<WebElement> linkList = driver.findElements(By.tagName("a"));
      //  for(WebElement element:linkList)
        //{
        	//String url = element.getAttribute("href");
        	//try {
        		
      
        	//}
      //catch(MalformedURLException) 	
        //}
        
       
        
        //9
        // how to count no. of radio buttons on a webpage
        List <WebElement> radiobuttons = driver.findElements(By.xpath("//input[@type='radio']"));
        System.out.println("Total radio button on webpage:" + radiobuttons.size());
        //driver.findElement(By.xpath("//input[@id='radio']")).click();
        for(WebElement el:radiobuttons)
        {
        	System.out.println(el.getText());
        }
        
        
        
        
        
        //10
        // How to click on Image 
        driver.findElement(By.xpath("//img[@title='openCart - Demo']")).click();
        if (driver.getTitle().equals("Image name"))
        {
        	System.out.println("Test Pass");
        }
        else 
        {
        	System.out.println("Test Failed");
        }
        
        //11 Double click, right click, drag and drop, mouse over
         //Right click 
        WebElement Button = driver.findElement(By.xpath("//input[@id='buttons']"));
        Actions act= new Actions(driver);
        act.contextClick(Button).perform();
       //Double click 
        
        WebElement Buttons = driver.findElement(By.xpath("//input[@id='buttonss']"));
        //Actions act = new Actions(driver);
        act.doubleClick(Buttons).perform();
        
        //Drag n drop
        

        WebElement Buttonss = driver.findElement(By.xpath("//input[@id='buttonss']"));
        WebElement  Source = driver.findElement(By.id("name"));
        WebElement  Target = driver.findElement(By.id("name"));
        //Action act = new Action()driver;
        act.dragAndDrop(Source, Target).perform();
        
        //Mouse over
        WebElement elements = driver.findElement(By.linkText("link"));
        //Action act = new Action (driver);
        act.moveToElement(elements).perform();
        
        
        
        //12
        //How to upload file 
        //1. if type = file   2. other robot method 
        //1. 1st method
        driver.findElement(By.xpath("//input[@id=value of id]")).sendKeys("file ka path");
        
        //2. method
       WebElement button = driver.findElement(By.xpath("//input[@id=value of id]"));
        //Action act =new Actions(driver);
        act.moveToElement(button).click().perform();
         Robot rb = new Robot();
         rb.delay(2000);
         StringSelection ss = new StringSelection("file ka path .txt");
         Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
         
         //perform contro + V action to paste file
         rb.keyPress(KeyEvent.VK_CONTROL);
         rb.keyPress(KeyEvent.VK_V);
         
         rb.keyRelease(KeyEvent.VK_CONTROL);
         rb.keyRelease(KeyEvent.VK_V);
         
         rb.keyPress(KeyEvent.VK_ENTER);
         rb.keyRelease(KeyEvent.VK_ENTER);
         
         
         //13 
         // How to handle alert
        //1. alert 2. Confirm alert   3. prompt alert
         //1. alert
         driver.findElement(By.xpath("//input[@id='value']")).click();
          //switch  to alert window
         driver.switchTo().alert().accept(); //ok button clicked        
         
         
         //2.Confirm alert
         driver.findElement(By.xpath("//input[@id='value']")).click();
       //switch  to alert window
         driver.switchTo().alert().accept(); //ok button clicked    
         driver.switchTo().alert().dismiss(); //cancel button clicked    
         
         //Prompt alert
         driver.findElement(By.xpath("//input[@id='value']")).click();
       //switch  to alert window
         driver.switchTo().alert().sendKeys("enter data ");
         driver.switchTo().alert().accept(); //ok button clicked  
         
         //14 How to handle web table
         
         
         
         
        //15 How to handle tooltip
        String actualTootltip=  driver.findElement(By.xpath("//input[@id='title']")).getAttribute("title");
        String expectedTooltip = "test";
        if (actualTooltip.equals(expectedTooltip))
        {
        	System.out.println("testpass");
        }
        	else 
        	{
        		System.out.println("testfail");
        	}
        
        
        //17 how to open new tab nd window 
        
        driver.get("https://www.google.com/");
        System.out.println("frist page" + driver.getTitle());
          
        
        //open new tab
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.facebook.com/");
        System.out.println("second tan" + driver.getTitle());
        
        
        //get window handle
        Set <String> windowHandles = driver.getWindowHandles();
        List <String> handles = new ArrayList<String>();
        handles.addAll(windowHandles);
        
        driver.close();
        driver.switchTo().window(handles.get(0));
        System.out.println("frist page" + driver.getTitle());

        
        
        
        
        
        //20 handling frame and iframe
        
        
        //21 How to scroll web page 1. vertical scroll, 2 Horizontal scroll
        //1. to scroll down the webpage pixel
        Js.executeScript("window.scrollBy(x-pixels,y-pixels)");
        //2. to scroll down the webpage by visubility of element'
        js.executeScript("aruments[0].scrollIntoView();",Element);
        // to scroll down the webpage at the bottom
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        // horizontal scroll
        js.executeScript("aruments[0].scrollIntoView();",Element);
  
        //1
        JavascriptExecutor js = (JavaExecutor)driver;
        Thread.sleep(3000);
        Js.executeScript("window.scrollBy(0,500)");
        //2
        WebElement Element = driver.findElement(By.className(linkText("BMI Calculator"));
        js.executeScript("aruments[0].scrollIntoView();",Element);

        //3 
        
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        
        //4
        
        WebElement Element = driver.findElement(By.id("BMI Calculator"));

        js.executeScript("aruments[0].scrollIntoView();",Element);


        
        
        
        
        
        
        
        //22 How to use AutoIT  File Upload
        // this is a third party tool we need a two tool 1 finder 2 editer
        
        
        
        
        
        //23how to automate date picker
        
        //24 Manage Browser Driver
        WebDriverManager.chromedriver().setup();
        WebDriverManager.edgedriver().setup();
        WebDriverManager.firefoxdriver().setup();


        
        //25 authentication popup
        driver.get("https://id:password@www.gogle.com");
        
        
        
        
        
        
        
        
        
        }
        
}
