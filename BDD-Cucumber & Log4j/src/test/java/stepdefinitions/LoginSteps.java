package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

import java.time.Duration;

public class LoginSteps {

    WebDriver driver;

    @Given("user in login page")
    public void user_in_login_page() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to(
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );
    }

    @When("user enters username and password")
    public void user_enters_username_and_password() {
        driver.findElement(By.xpath("//input[@placeholder='Username']"))
                .sendKeys("Admin");

        driver.findElement(By.xpath("//input[@placeholder='Password']"))
                .sendKeys("admin123");
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        driver.findElement(By.xpath("//button[normalize-space()='Login']"))
                .click();
    }

    @Then("user navigates to homepage")
    public void user_navigates_to_homepage() {
        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}