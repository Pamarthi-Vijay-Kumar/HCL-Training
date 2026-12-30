
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class BrowserControl {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        // BR-01:
        driver.navigate().to("https://www.demoblaze.com/");
        // BR-02:
        driver.manage().window().maximize();
        Dimension dimension = driver.manage().window().getSize();
        Point position = driver.manage().window().getPosition();
        System.out.println("Window Size: " + dimension);
        System.out.println("Window Position: " + position);
        // BR-03:
        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
        // BR-13:
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // BR-04:
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Phones"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6"))).click();
        System.out.println("Product Page: " + driver.getTitle());
        // BR-05:
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
        // BR-06:
        String originalWindow = driver.getWindowHandle();
        driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
        driver.navigate().to("https://www.google.com/");
        // BR-07:
        System.out.println("New Tab Title: " + driver.getTitle());
        System.out.println("New Tab URL: " + driver.getCurrentUrl());
        driver.switchTo().window(originalWindow);
        System.out.println("Original Tab Title: " + driver.getTitle());
        System.out.println("Original Tab URL: " + driver.getCurrentUrl());
        // BR-08:
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                driver.close();
            }
        }
        driver.switchTo().window(originalWindow);
        System.out.println("Original Session Active: " + driver.getTitle());
        // BR-09:
        driver.navigate().to("https://demoqa.com/browser-windows");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("windowButton"))).click();
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                System.out.println("New Window Title: " + driver.getTitle());
                System.out.println("New Window URL: " + driver.getCurrentUrl());
                driver.close();
            }
        }
        driver.switchTo().window(originalWindow);
        // BR-10:
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert confirm = driver.switchTo().alert();
        System.out.println("Confirm Text: " + confirm.getText());
        confirm.dismiss();
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("Hello Selenium");
        prompt.accept();
        // BR-11:
        driver.navigate().to("https://the-internet.herokuapp.com/iframe");
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));
        WebElement frameText = driver.findElement(By.id("tinymce"));
        frameText.clear();
        frameText.sendKeys("Selenium Frame Practice");
        driver.switchTo().defaultContent();
        System.out.println("Returned to Main Document");
        // BR-12:
        driver.navigate().to("https://www.demoblaze.com/");
        Set<Cookie> cookies = driver.manage().getCookies();
        for (Cookie cookie : cookies) {
            System.out.println("Cookie Name: " + cookie.getName());
        }
        // BR-14:
        String expectedURL = "https://www.demoblaze.com/";
        driver.navigate().refresh();
        wait.until(ExpectedConditions.urlToBe(expectedURL));
        System.out.println("Current URL: " + driver.getCurrentUrl());
        if (driver.getCurrentUrl().equals(expectedURL)) {
            System.out.println("Refresh Verification Passed");
        }
        // BR-15:
        //driver.close();
        driver.quit();

    }
}
