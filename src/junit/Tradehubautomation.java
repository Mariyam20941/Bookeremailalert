package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Tradehubautomation {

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
    public void loginAndNavigateMenus() throws InterruptedException {
        try {
            // --- LOGIN ---
            driver.findElement(By.id("login__input-username")).sendKeys("sccasns1@test.celtrino.com");
            driver.findElement(By.id("login__input-password")).sendKeys("password");
            WebElement loginBtn = driver.findElement(By.id("login__login-button"));
            loginBtn.click();

            // Wait for dashboard
            wait.until(ExpectedConditions.urlContains("/dashboard"));
            System.out.println("✅ Login successful, dashboard loaded.");

            // --- OPEN SIDE MENU ---
            WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu-open-button")));
            js.executeScript("arguments[0].click();", menuButton);
            Thread.sleep(1000); // menu animation

            // --- GET ALL MAIN MENU ITEMS ---
            List<WebElement> menuItems = driver.findElements(
                    By.xpath("//div[contains(@class,'side-menu') or contains(@class,'sidebar')]//a | //div[contains(@class,'side-menu') or contains(@class,'sidebar')]//button")
            );

            System.out.println("Total main menu items found: " + menuItems.size());

            // Iterate all menu items
            for (int i = 0; i < menuItems.size(); i++) {
                try {
                    // Re-fetch menu items to avoid stale elements
                    menuItems = driver.findElements(
                            By.xpath("//div[contains(@class,'side-menu') or contains(@class,'sidebar')]//a | //div[contains(@class,'side-menu') or contains(@class,'sidebar')]//button")
                    );

                    WebElement item = menuItems.get(i);
                    String itemName = item.getText().trim();
                    if (itemName.isEmpty()) continue;

                    System.out.println("🔹 Clicking menu item: " + itemName);

                    // Scroll into view and click
                    js.executeScript("arguments[0].scrollIntoView(true);", item);
                    try {
                        item.click(); // try normal click first
                    } catch (Exception e) {
                        js.executeScript("arguments[0].click();", item); // fallback JS click
                    }

                    Thread.sleep(1500); // wait for animation/navigation

                    // Check for submenus and click if available
                    List<WebElement> subMenus = driver.findElements(
                            By.xpath("//div[contains(@class,'side-menu') or contains(@class,'sidebar')]//a[contains(@href,'page') or contains(@class,'submenu')]")
                    );
                    for (WebElement sub : subMenus) {
                        String subName = sub.getText().trim();
                        if (subName.isEmpty()) continue;
                        System.out.println("   → Submenu: " + subName);
                        js.executeScript("arguments[0].scrollIntoView(true);", sub);
                        try {
                            sub.click();
                        } catch (Exception e) {
                            js.executeScript("arguments[0].click();", sub);
                        }
                        Thread.sleep(1000);
                    }

                    // Reopen the menu after each main menu click to avoid disappearing menu
                    menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu-open-button")));
                    js.executeScript("arguments[0].click();", menuButton);
                    Thread.sleep(1000);

                } catch (Exception e) {
                    System.out.println("❌ Failed on menu item index " + i + " → " + e.getMessage());
                }
            }

            // --- NAVIGATE TO 'MY CUSTOMERS' → 'CREATE INVOICE' ---
            WebElement myCustomers = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(@class,'side-menu__menu-item-text') and text()='My Customers']")));
            js.executeScript("arguments[0].scrollIntoView(true);", myCustomers);
            js.executeScript("arguments[0].click();", myCustomers);
            Thread.sleep(1000);
            System.out.println("✅ Clicked 'My Customers'");

            WebElement createInvoice = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(@href,'/document/select-customer/page') and contains(text(),'Create Invoice')]")));
            js.executeScript("arguments[0].click();", createInvoice);
            System.out.println("✅ Clicked 'Create Invoice'");

        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
        }
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
