


package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Onboard {

    EdgeDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @Before
    public void setup() {
        System.out.println("========== TEST STARTED ==========");

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/booker/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        js = (JavascriptExecutor) driver;

        System.out.println("Browser launched and application opened");
    }

    @Test
    public void loginAndNavigateDashboard() throws InterruptedException {

        System.out.println("STEP 1: Performing Login");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("login__input-username")));
        username.sendKeys("bookerCC@test.celtrino.com");
        System.out.println("Username entered");

        driver.findElement(By.id("login__input-password")).sendKeys("password");
        System.out.println("Password entered");

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("login__login-button")));
        js.executeScript("arguments[0].click();", loginBtn);

        System.out.println("Login button clicked");

        wait.until(ExpectedConditions.urlContains("/dashboard"));
        System.out.println("Login successful - Dashboard loaded");

        Thread.sleep(2000);

        // Open sidebar if collapsed
        try {
            WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
            if (menuToggle.isDisplayed()) {
                js.executeScript("arguments[0].click();", menuToggle);
                System.out.println("Sidebar expanded");
                Thread.sleep(500);
            }
        } catch (Exception ignored) {}

        System.out.println("STEP 2: Navigating to Customer Care");

        WebElement customerCare = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("main-navigation-customer-care")));
        js.executeScript("arguments[0].click();", customerCare);
        System.out.println("Customer Care menu clicked");

        WebElement onboardEmail = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("main-navigation-/onboard-email")));
        js.executeScript("arguments[0].click();", onboardEmail);
        System.out.println("Onboard Email selected");

        String customerName = "Booker Customer Care"; 
        System.out.println("STEP 3: Sending email to " + customerName); 
        sendEmailToCustomer(customerName); 
        System.out.println("Email process completed for " + customerName); 
        } 
    public void sendEmailToCustomer(String customerName) throws InterruptedException 
    { 
    	System.out.println("Locating Send Email button for: " + customerName);
    	
    	String dynamicXpath = "//*[@id='pn_id_5-table']//td[normalize-space()='" + customerName + "']" + "/following-sibling::td//button";
    	
    	System.out.println("Using XPath: " + dynamicXpath); 
    	
    	WebElement sendEmailBtn = wait.until( ExpectedConditions.elementToBeClickable( By.xpath(dynamicXpath)));
    	
    	js.executeScript("arguments[0].scrollIntoView(true);", sendEmailBtn); 
    	
    	js.executeScript("arguments[0].click();", sendEmailBtn); 
    	
    	System.out.println("Send Email button clicked");
    	
    	// Click Send Email button in popup/dialog 
    	
    	WebElement confirmSendBtn = wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//button[.//span[normalize-space()='Send Email']]") ) );
    	
    	js.executeScript("arguments[0].click();", confirmSendBtn);
    	
    	wait.until( ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[contains(text(),'send email to all users')]") ) );
    	
    	// Small hard wait so dialog stays 
    	
    	Thread.sleep(500); 
    	
    } 
    
    public void handleConfirmation(boolean sendEmail)
    
    { if (sendEmail)
    
    { 
    	WebElement yesBtn = wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//button[normalize-space()='Yes']") ) );
    	
    	js.executeScript("arguments[0].click();", yesBtn); 
    	
    	// ✅ Wait for confirmation after clicking YES
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[contains(text(),'Email sent')]") ));
    	
    	// ✅ Now print (this WILL appear) 
    	
    	System.out.println("Mail sent successfully");
    	
    } 
    
    else 
    
    { 
    	
    	WebElement noBtn = wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//button[normalize-space()='No']") ) );
    
    js.executeScript("arguments[0].click();", noBtn); 
    
    System.out.println("Mail sending cancelled");
    
    }
    }
    
    	
    	

    
   /* public void sendEmailToCustomer1(String customerName) throws InterruptedException {


        WebElement confirmSendBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[.//span[normalize-space()='Send Email']]")));

        js.executeScript("arguments[0].click();", confirmSendBtn);
        System.out.println("Popup 'Send Email' button clicked");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'send email to all users')]")));

        System.out.println("Confirmation dialog appeared");

        Thread.sleep(500);

        // Call confirmation handler
        handleConfirmation(true);
    }

    public void handleConfirmation(boolean sendEmail) {

        if (sendEmail) {
            System.out.println("Confirming email send (YES)");

            WebElement yesBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[normalize-space()='Yes']")));

            js.executeScript("arguments[0].click();", yesBtn);

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Email sent')]")));

            System.out.println("Mail sent successfully");

        } else {
            System.out.println("Cancelling email send (NO)");

            WebElement noBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[normalize-space()='No']")));

            js.executeScript("arguments[0].click();", noBtn);

            System.out.println("Mail sending cancelled");
        }
    }*/

    @After
    public void tearDown() {
        driver.quit();
        System.out.println("Browser closed");
        System.out.println("========== TEST FINISHED ==========");
    }
}

