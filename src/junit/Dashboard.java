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

public class Dashboard {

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
        openSidebarIfCollapsed();

        // --- Expand all top-level menus ---
        List<WebElement> topMenus = driver.findElements(By.cssSelector("mat-expansion-panel-header"));
        System.out.println("Total top-level menus found: " + topMenus.size());

        for (WebElement menu : topMenus) {
            js.executeScript("arguments[0].scrollIntoView(true);", menu);
            Thread.sleep(500);

            String menuName = menu.getText().trim();
            System.out.println("🔹 Opening menu: " + menuName);

            js.executeScript("arguments[0].click();", menu);
            Thread.sleep(1000);

         // Product Catalogue
            WebElement productCatalogue = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='side-menu__menu-item-text' and normalize-space(text())='Product Catalogue']")));
            js.executeScript("arguments[0].scrollIntoView(true);", productCatalogue);
            js.executeScript("arguments[0].click();", productCatalogue);
            wait.until(ExpectedConditions.urlContains("/products/catalogue"));
            Thread.sleep(2000);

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

       

            

            // --- Now locate FAQ fresh after navigation ---
            WebElement FAQ = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='side-menu__menu-item-text' and normalize-space(text())='FAQ']")));
            js.executeScript("arguments[0].scrollIntoView(true);", FAQ);
            js.executeScript("arguments[0].click();", FAQ);
            wait.until(ExpectedConditions.urlContains("/faq"));
            Thread.sleep(7000);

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
            
            // --- Product Upload (same as before) ---
            WebElement productUpload = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='side-menu__menu-item-text' and normalize-space(text())='Product Upload']")));
            js.executeScript("arguments[0].scrollIntoView(true);", productUpload);
            js.executeScript("arguments[0].click();", productUpload);
            wait.until(ExpectedConditions.urlContains("/products/upload"));
            Thread.sleep(2000);

            // Navigate back to dashboard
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


        System.out.println("✅ All top-level menus expanded and special menus handled successfully!");
    }
    }

    private void openSidebarIfCollapsed() throws InterruptedException {
		// TODO Auto-generated method stub
    	 try {
    	        WebElement menuToggle = driver.findElement(By.id("menu-open-button"));
    	        if (menuToggle.isDisplayed()) {
    	            js.executeScript("arguments[0].click();", menuToggle);
    	            Thread.sleep(1000);
    	        }
    	    } catch (Exception ignored) {}
		
	}

	@After
    public void teardown() {
        driver.quit();
    }
}