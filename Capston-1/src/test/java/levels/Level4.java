
package levels;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.NoSuchElementException;

import java.util.List;
public class Level4 {

    private WebDriver driver;

    public Level4(WebDriver driver) {
        this.driver = driver;
    }
    private By allrows = By.cssSelector("#studentTable tbody tr");
    private By allnav = By.cssSelector("#mainNav a");
    private By search = By.id("studentSearch");
    private By searchBtn = By.id("searchBtn");
    private By studentname = By.id("studentName");
    private By invalid = By.id("invalidElement");
    private By editBtn = By.xpath("//*[@id='studentTable']/tbody/tr[1]/td[5]/button[2]");
    private By saveBtn = By.id("saveStudentBtn");
    private By studentStatus = By.xpath("//tr[@data-roll='23CSE001']//td[@class='status']");
    public void performOperations(String roll) {
        List<WebElement> rows = CommonExtensions.list(driver, allrows);
        System.out.println("Total Student Rows: " + rows.size());
        List<WebElement> nav = CommonExtensions.list(driver, allnav);
        System.out.println("Navigation Links:");
        CommonExtensions.Display(nav);
        CommonExtensions.enter(driver, search, "INVALID999");
        CommonExtensions.click(driver, searchBtn);
        driver.navigate().refresh();
        List<WebElement> result = CommonExtensions.getAll(driver, allrows);
        int visibleRows = 0;
        for (WebElement row : result) {
            if (row.isDisplayed()) {
                visibleRows++;
            }
        }
        if (visibleRows == 0) {
            System.out.println("No student found");
        } else {
            System.out.println("Student records found: " + visibleRows);
        }
        CommonExtensions.checkElements(driver, studentname);
        try {
            driver.findElement(invalid);
        } catch (NoSuchElementException e) {
            System.out.println("NoSuchElementException handled successfully");
        }
        CommonExtensions.click(driver, editBtn);
        System.out.println("Edit button clicked for 23CSE001");
        CommonExtensions.waitAndClick(driver, saveBtn);
        System.out.println("Save button clicked");
        WebElement oldElement = driver.findElement(studentStatus);
        System.out.println("Old Status: " + oldElement.getText());
        driver.navigate().refresh();
        WebElement newElement = CommonExtensions.visible(driver, studentStatus);
        System.out.println("New Status: " + newElement.getText());
    }
}
