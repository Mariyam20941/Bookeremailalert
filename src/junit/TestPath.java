/*package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TestPath {

    EdgeDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @Before
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void loginAndNavigateDashboard() throws InterruptedException {
        // --- Login ---
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login__input-username")));
        username.sendKeys("sccasns1@test.celtrino.com");
        driver.findElement(By.id("login__input-password")).sendKeys("password");

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login__login-button")));
        js.executeScript("arguments[0].scrollIntoView(true);", loginBtn);
        js.executeScript("arguments[0].click();", loginBtn);

        // --- Wait for dashboard to load ---
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        Thread.sleep(2000);

        // --- Open sidebar if collapsed ---
        try {
            WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
            if (menuToggle.isDisplayed()) {
                js.executeScript("arguments[0].click();", menuToggle);
                Thread.sleep(3000);
            }
        } catch (Exception ignored) {}

        // --- Menu items to test ---
        
     // --- Click to expand 'My Customers' menu ---
     // --- Expand "My Customers" menu ---
     // Step 1: Click "My Customers" to expand submenu
        WebElement myCustomers = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[contains(@class,'side-menu__menu-item-text') and normalize-space(text())='My Customers']")));
        js.executeScript("arguments[0].scrollIntoView(true);", myCustomers);
        js.executeScript("arguments[0].click();", myCustomers);

        // Optional: small pause for accordion animation
        Thread.sleep(500); 
        System.out.println("My customers clicked");
        Thread.sleep(3000);
        
     // Step 1: Locate the arrow next to "My Customers" and click it
        WebElement arrow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("/html/body/app-root/div/app-main/div/div/p-sidebar/div/div[2]/app-side-menu/div/mat-accordion/div[2]/mat-expansion-panel/mat-expansion-panel-header/span[2]")));


        // Optional: small pause to allow the animation to complete
        Thread.sleep(500);
    }

        /*Step 2: Now click "Create Invoice" inside the expanded submenu
        WebElement createInvoice = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@id='main-navigation-/document/select-customer/page']")));
        js.executeScript("arguments[0].scrollIntoView(true);", createInvoice);
        js.executeScript("arguments[0].click();", createInvoice);

        // Step 3: Wait for the Create Invoice page to load
        wait.until(ExpectedConditions.urlContains("/document/select-customer/page"));
        Thread.sleep(2000);

            
         // --- Navigate back to Dashboard directly ---
            driver.navigate().to("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/dashboard");
            wait.until(ExpectedConditions.urlContains("/dashboard"));
            Thread.sleep(2000);

        
     // Wait for Product Catalogue menu
     // --- Click on Product Catalogue ---
        WebElement productCatalogue = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@class='side-menu__menu-item-text' and normalize-space(text())='Product Catalogue']")));
        js.executeScript("arguments[0].scrollIntoView(true);", productCatalogue);
        js.executeScript("arguments[0].click();", productCatalogue);

        // Wait for Product Catalogue page to load
        wait.until(ExpectedConditions.urlContains("/products/catalogue"));
        Thread.sleep(2000);

        // --- Navigate back to Dashboard directly ---
        driver.navigate().to("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/dashboard");
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        Thread.sleep(2000);
        
        try {
            WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
            if (menuToggle.isDisplayed()) {
                js.executeScript("arguments[0].click();", menuToggle);
                Thread.sleep(500);
            }
        } catch (Exception ignored) {}
        

        // --- Click on Product Upload ---
        WebElement productUpload = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@class='side-menu__menu-item-text' and normalize-space(text())='Product Upload']")));
        js.executeScript("arguments[0].scrollIntoView(true);", productUpload);
        js.executeScript("arguments[0].click();", productUpload);

        // Wait for Product Upload page to load
        wait.until(ExpectedConditions.urlContains("/products/upload"));
        Thread.sleep(2000);
        
        // --- Navigate back to Dashboard directly ---
        driver.navigate().to("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/dashboard");
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        Thread.sleep(2000);
        
        
        
    }
    
    



    @After
    public void teardown() {
        driver.quit();
    }
}*/
