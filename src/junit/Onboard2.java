package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Onboard2 {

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
    public void loginAndSendEmailToCustomer() throws InterruptedException {

        System.out.println("STEP 1: Performing Login");

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("login__input-username")));
        username.sendKeys("bookerCC@test.celtrino.com");

        driver.findElement(By.id("login__input-password"))
                .sendKeys("password");

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("login__login-button")));

        js.executeScript("arguments[0].click();", loginBtn);

        wait.until(ExpectedConditions.urlContains("/dashboard"));
        System.out.println("Login successful - Dashboard loaded");


        // Expand sidebar if needed
        try {
            WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
            if (menuToggle.isDisplayed()) {
                js.executeScript("arguments[0].click();", menuToggle);
                System.out.println("Sidebar expanded");
            }
        } catch (Exception ignored) {}


        System.out.println("STEP 2: Navigate to Customer Care");

        WebElement customerCare = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("main-navigation-customer-care")));
        js.executeScript("arguments[0].click();", customerCare);

        WebElement onboardEmail = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("main-navigation-/onboard-email")));
        js.executeScript("arguments[0].click();", onboardEmail);

        System.out.println("Onboard Email page opened");


        // STEP 3 – Send Email to Specific Customer
        sendEmailToCustomer("Booker Customer Care");
    }


    public void sendEmailToCustomer(String customerName) throws InterruptedException {

        System.out.println("STEP 3: Finding customer: " + customerName);

        String rowXpath =
                "//table//tr[td[normalize-space()='" + customerName + "']]";

        String buttonXpath =
                rowXpath + "//button";

        System.out.println("Using XPath: " + buttonXpath);

        // 1️⃣ Wait until row exists in DOM
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(rowXpath)));

        // 2️⃣ Wait until button is visible
        WebElement sendEmailBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(buttonXpath)));

        // 3️⃣ Wait until button is actually enabled
        wait.until(driver -> sendEmailBtn.isDisplayed() && sendEmailBtn.isEnabled());

        // 4️⃣ Scroll to center of screen (better than true)
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", sendEmailBtn);

        // 5️⃣ Final wait until clickable
        wait.until(ExpectedConditions.elementToBeClickable(sendEmailBtn));

        // 6️⃣ Click normally first
        try {
            sendEmailBtn.click();
        } catch (Exception e) {
            // If normal click fails, fallback to JS click
            js.executeScript("arguments[0].click();", sendEmailBtn);
        }

        System.out.println("Send Email clicked for: " + customerName);
    
    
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

	



    @After
    public void tearDown() {

        driver.quit();
        System.out.println("Browser closed");
        System.out.println("========== TEST FINISHED ==========");
    }
}
