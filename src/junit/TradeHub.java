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

public class TradeHub {

    EdgeDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @Before
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://celtrinosmartadminexpresstradehub-test.azurewebsites.net/supplychainconnect/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void animateAllMenus() throws InterruptedException {
        // Login
        driver.findElement(By.id("login__input-username")).sendKeys("sccasns1@test.celtrino.com");
        driver.findElement(By.id("login__input-password")).sendKeys("password");
        WebElement loginBtn = driver.findElement(By.id("login__login-button"));
        js.executeScript("arguments[0].click();", loginBtn);

        // Wait for dashboard
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        System.out.println("✅ Login successful");

        // Open side menu
        WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu-open-button")));
        js.executeScript("arguments[0].click();", menuButton);
        Thread.sleep(1000);

        // Get all top-level menu items
        List<WebElement> topMenus = driver.findElements(
                By.xpath("//div[contains(@class,'side-menu')]//div[contains(@class,'side-menu__menu-item-text')]")
        );

        for (int i = 0; i < topMenus.size(); i++) {
            try {
                // Re-fetch top menus to avoid stale element
                topMenus = driver.findElements(
                        By.xpath("//div[contains(@class,'side-menu')]//div[contains(@class,'side-menu__menu-item-text')]")
                );

                WebElement menu = topMenus.get(i);
                String menuName = menu.getText().trim();
                if (menuName.isEmpty()) continue;

                System.out.println("🔹 Clicking menu: " + menuName);
                js.executeScript("arguments[0].scrollIntoView(true);", menu);
                js.executeScript("arguments[0].click();", menu);
                Thread.sleep(1000); // wait for submenu animation

                // Get submenus of this menu
                List<WebElement> subMenus = menu.findElements(
                        By.xpath(".//ancestor::li//ul//li//div[contains(@class,'side-menu__menu-item-text')]")
                );

                for (WebElement sub : subMenus) {
                    String subName = sub.getText().trim();
                    if (!subName.isEmpty()) {
                        System.out.println("   ➡ Submenu: " + subName);
                        js.executeScript("arguments[0].scrollIntoView(true);", sub);
                        js.executeScript("arguments[0].click();", sub);
                        Thread.sleep(800); // small animation
                    }
                }

            } catch (Exception e) {
                System.out.println(" Failed on menu: " + e.getMessage());
            }
        }
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
