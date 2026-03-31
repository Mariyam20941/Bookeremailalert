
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

public class Tradehub1 {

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
        Thread.sleep(2000); // optional short wait for animations

        // --- Open sidebar if collapsed ---
        try {
            WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
            if (menuToggle.isDisplayed()) {
                js.executeScript("arguments[0].click();", menuToggle);
                Thread.sleep(500);
            }
        } catch (Exception ignored) {}

        // --- Print only top-level menus (first 8) ---
        List<WebElement> menuItems = driver.findElements(By.cssSelector(".side-menu__menu-item-text"));
        int topLevelCount = Math.min(menuItems.size(), 8);
        System.out.println("Total top-level menus: " + topLevelCount);
        for (int i = 0; i < topLevelCount; i++) {
            WebElement menu = menuItems.get(i);
            System.out.println("Menu: " + menu.getText().trim());
        }

        // --- Navigate to "My Customers" → "Create Invoice" ---
     // --- Navigate to "My Customers" → "Create Invoice" ---
        try {
            // 1. Wait until "My Customers" exists in DOM
            By myCustomersLocator = By.xpath("/html/body/app-root/div/app-main/div/div/p-sidebar/div/div[2]/app-side-menu/div/mat-accordion/div[2]/mat-expansion-panel/mat-expansion-panel-header/span[1]/mat-panel-description/a/div");
            WebElement myCustomers = wait.until(ExpectedConditions.visibilityOfElementLocated(myCustomersLocator));

            // 2. Find the expansion indicator inside the header
            WebElement indicator = myCustomers.findElement(By.xpath(".//span[contains(@class,'mat-expansion-indicator')]"));

            // 3. Check rotation and expand if collapsed
            String rotation = indicator.getCssValue("transform");
            if (rotation.contains("0")) { // collapsed
                js.executeScript("arguments[0].scrollIntoView(true);", myCustomers);
                js.executeScript("arguments[0].click();", myCustomers);
                Thread.sleep(500); // wait for animation
            }

            // 4. Click "Create Invoice" submenu
            By createInvoiceLocator = By.xpath("/html/body/app-root/div/app-main/div/div/p-sidebar/div/div[2]/app-side-menu/div/mat-accordion/div[2]/mat-expansion-panel/div/div/div[1]/div/a");
            WebElement createInvoice = wait.until(ExpectedConditions.elementToBeClickable(createInvoiceLocator));

            js.executeScript("arguments[0].scrollIntoView(true);", createInvoice);
            js.executeScript("arguments[0].click();", createInvoice);

            // 5. Wait for page load
            wait.until(ExpectedConditions.urlContains("/document/select-customer/page"));
            System.out.println("✅ Navigated to Create Invoice page successfully!");

        } catch (Exception e) {
            System.out.println("⚠️ Failed to navigate to Create Invoice: " + e.getMessage());
        }

    }


    @After
    public void teardown() {
        driver.quit();
    }
}
