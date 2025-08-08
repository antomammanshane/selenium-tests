package package25;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Class25 {

	public static void main(String[] args) throws InterruptedException {
		
		        System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\AntoMamman.S\\\\eclipse-workspace\\\\Jul25\\\\Driver\\\\chromedriver.exe");


		        WebDriver driver = new ChromeDriver();

		        driver.get("https://play.decathlon.in/facility-details/Pickle-Ball/3d5a46e4-37af-11f0-bb66-f3447827a514?utm_source=sharebutton&utm_medium=decathlon_play_partner_app&utm_campaign=externalshare");

		        driver.manage().window().maximize();
		        
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='p-0082c3']")));
		        
		      //  Thread.sleep(2000);
		        
		        
		        
		        WebElement element = driver.findElement(By.xpath("//span[@class='p-0082c3']"));
		        	
		       String S = element.getText();
		       
		       System.out.println(S);
		       
		       driver.quit();
		        
		        
		       
		        
		        //driver.findElement(By.xpath("//div[@class='Account nav-item dropdown']")).click();
		       // driver.findElement(By.xpath("//button[@class=\"btn-bookNow dplay-Semantic-Bg-Color\"]")).click();
		       		
		        //driver.findElement(By.name("username")).sendKeys("Admin");
				//driver.findElement(By.name("password")).sendKeys("admin123");

		        
		       // driver.quit();

		    }

		

}


