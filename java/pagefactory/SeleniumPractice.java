package pagefactory;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class SeleniumPractice {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        try {
            driver.get("https://demoapps.qspiders.com/ui?scenario=1");

            Thread.sleep(5000);
            driver.findElement(By.xpath("//label[text()='Name']/following::input[@placeholder='Enter your name']"))
                  .sendKeys("Pooja Arun More");
            Thread.sleep(5000);

            driver.findElement(By.xpath("//ul//li//a//section[text()='Link']")).click();
            Thread.sleep(5000);

            if (driver.findElement(By.xpath("//ul//li//a[text()='Men']")).isDisplayed()) {
                System.out.println("Element present");
            } else {
                System.out.println("Element not present");
            }
            Thread.sleep(5000);

            driver.findElement(By.xpath("//ul//li//a[text()='Link in New Tab']")).click();
            Thread.sleep(5000);

            driver.findElement(By.xpath("//ul//li//a[text()='Contact Us']")).click();
            
            Thread.sleep(5000);
            

            if (driver.findElement(By.xpath("//ul//li//a[text()='Men']")).isDisplayed()) {
                System.out.println("Element present ***************");
            } else {
                System.out.println("Element not present");
            }

            Set<String> listOfTab=driver.getWindowHandles();

            for(String s : listOfTab) {
            	
            	driver.switchTo().window(s);
            	String title = driver.getTitle();
            	if(title.equals("Demoapps | Qspider")) {
            		Thread.sleep(5000);
            		System.out.println(title);
            		 if (driver.findElement(By.xpath("//div[@id='root']/div[text()='Contact Us']")).isDisplayed()) {
                         System.out.println("Contact us present");
                     } else {
                         System.out.println("Contact us not present");
                     }

            		
            	}
            	
            	if (driver.findElement(By.xpath("//ul//li//a[text()='Men']")).isDisplayed()) {
                    System.out.println("Element present *************** to check controll");
                } else {
                    System.out.println("Element not present");
                }

            	
            }
            
           
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
