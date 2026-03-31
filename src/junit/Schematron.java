package junit;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Schematron {
	
	EdgeDriver driver = new EdgeDriver();
	WebDriverWait wait;
	 JavascriptExecutor js;
	
	@Before
	
	 public void setup() {
        
        driver.manage().window().maximize();
        driver.get("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/peppol/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
	}
      @Test
      
      public void login() throws InterruptedException
        
      {
    	  driver.findElement(By.id("login__input-username")).sendKeys("suppabc@celtrino.com");
    	  driver.findElement(By.id("login__input-password")).sendKeys("password");
    	  
    	  WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login__login-button")));
          js.executeScript("arguments[0].scrollIntoView(true);", loginBtn);
          js.executeScript("arguments[0].click();", loginBtn);
          

          
          wait.until(ExpectedConditions.urlContains("peppol/dashboard"));
          Thread.sleep(2000);
          
          if (driver.getCurrentUrl().contains("peppol/dashboard")) {
              System.out.println("Login successful – Dashboard loaded");
          } else {
              System.out.println("Login failed ");
              
              Thread.sleep(3000);
          }
          // --- Open sidebar if collapsed ---
          try {
              WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
              if (menuToggle.isDisplayed()) {
                  js.executeScript("arguments[0].click();", menuToggle);
                  Thread.sleep(500);
              }
          } catch (Exception ignored) {}

          

       // My Customers
          WebElement MyCustomers = wait.until(
              ExpectedConditions.elementToBeClickable(By.xpath("//div[normalize-space()='My Customers']"))
          );
          js.executeScript("arguments[0].click();", MyCustomers);
          Thread.sleep(3000);

          
          System.out.println("My Customers clicked") ;      

          WebElement CreateInvoice = wait.until(
                  ExpectedConditions.elementToBeClickable(
                          By.xpath("//*[@id=\"main-navigation-/document/select-customer/page\"]")
                  )
          );
          js.executeScript("arguments[0].click();", CreateInvoice);
          
          System.out.println("Create Invoice clicked");


          if (driver.getCurrentUrl().contains("peppol/dashboard")) {
              System.out.println("Login successful – Dashboard loaded");
          } else {
              System.out.println("Login failed ");
              
              Thread.sleep(3000);
          }
          

    	
      }
      
      

	@After
	
	public void teardown()
	{
		driver.quit();
	}
}
