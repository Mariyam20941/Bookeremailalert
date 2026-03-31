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

public class Amazon {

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
        
     // --- Expand all top-level menus one by one ---
        try {
            // Wait until at least one top-level menu is visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("mat-expansion-panel-header")));

            // Get all top-level menu headers
            List<WebElement> topMenus = driver.findElements(By.cssSelector("mat-expansion-panel-header"));

            System.out.println("Total top-level menus found: " + topMenus.size());

         // Loop through each top-level menu
            for (int i = 0; i < topMenus.size(); i++) {
                WebElement menu = topMenus.get(i);

                // Scroll into view
                js.executeScript("arguments[0].scrollIntoView(true);", menu);
                Thread.sleep(500);

                // Get menu name text
                String menuName = menu.getText().trim();
                System.out.println("🔹 Opening menu: " + menuName);

                // Click to expand using JavaScript (to avoid intercept issues)
                js.executeScript("arguments[0].click();", menu);

                // Wait for submenu animation (optional)
                Thread.sleep(1000);

                // --- Special handling for Product Catalogue ---
                if (menuName.equalsIgnoreCase("Product Catalogue")) {
                    WebElement productCatalogue = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@class='side-menu__menu-item-text' and normalize-space(text())='Product Catalogue']")));
                    js.executeScript("arguments[0].scrollIntoView(true);", productCatalogue);
                    js.executeScript("arguments[0].click();", productCatalogue);

                    // Wait for Product Catalogue page to load
                    wait.until(ExpectedConditions.urlContains("/products/catalogue"));
                    Thread.sleep(2000);

                    // Navigate back to Dashboard
                    driver.navigate().to("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/dashboard");
                    wait.until(ExpectedConditions.urlContains("/dashboard"));
                    Thread.sleep(2000);

                    // Re-open menu toggle if necessary
                    try {
                        WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
                        if (menuToggle.isDisplayed()) {
                            js.executeScript("arguments[0].click();", menuToggle);
                            Thread.sleep(500);
                        }
                    } catch (Exception ignored) {}
                }

                // --- Special handling for Product Upload ---
                if (menuName.equalsIgnoreCase("Product Upload")) {
                    WebElement productUpload = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@class='side-menu__menu-item-text' and normalize-space(text())='Product Upload']")));
                    js.executeScript("arguments[0].scrollIntoView(true);", productUpload);
                    js.executeScript("arguments[0].click();", productUpload);

                    // Wait for Product Upload page to load
                    wait.until(ExpectedConditions.urlContains("/products/upload"));
                    Thread.sleep(2000);

                    // Navigate back to Dashboard
                    driver.navigate().to("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/dashboard");
                    wait.until(ExpectedConditions.urlContains("/dashboard"));
                    Thread.sleep(2000);

                    // Re-open menu toggle if necessary
                    try {
                        WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
                        if (menuToggle.isDisplayed()) {
                            js.executeScript("arguments[0].click();", menuToggle);
                            Thread.sleep(500);
                        }
                    } catch (Exception ignored) {}
                }

                // Optional: collapse again (if you want toggle animation)
                // js.executeScript("arguments[0].click();", menu);
                // Thread.sleep(500);
            }

            System.out.println("✅ All top-level menus expanded and Product menus handled successfully!");

        } catch (Exception e) {
            System.out.println("⚠️ Failed to expand menus: " + e.getMessage());
        }
    }


  

    @After
    public void teardown() {
        driver.quit();
    }

	

}

