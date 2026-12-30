package levels;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Level3 {
    private WebDriver driver;
    public Level3(WebDriver driver){
        this.driver=driver;
    }
    private By lnk1=By.xpath("//h2[text()='Student Management']");
    private By lnk2=By.xpath("//button[normalize-space()='Search']");
    private By lnk3=By.xpath("//input[contains(@id,'student')]");
    private By lnk4=By.xpath("//input[starts-with(@id,'student')]");
    private By lnk5=By.xpath("//label[@for='studentEmail']/following::input[1]");
    private By lnk6=By.xpath("//*[@id='studentTable']/tbody/tr[1]");
    private By lnk7=By.xpath("//*[@id='studentTable']/tbody/tr[1]/td[5]/button[2]");
    private By lnk8=By.xpath("//input[@id='terms' and @type='checkbox'] ");
    private By lnk9=By.xpath("//tbody//tr[2]");
    private By lnk10 = By.xpath("//input[@id='studentName']/parent::form");
    private By lnk11 = By.xpath("//form[@id='studentForm']/child::input");
    private By lnk12 = By.xpath("//input[@id='studentName']/ancestor::section");
    private By lnk13 = By.xpath("//form[@id='studentForm']/descendant::input");
    private By lnk14 = By.xpath("//input[@id='username']/following-sibling::input");
    private By lnk15 = By.xpath("//input[@id='password']/preceding-sibling::input");

    public void performLevel3(String email){
        CommonExtensions.print(driver,lnk1);
        CommonExtensions.click(driver,lnk2);
        CommonExtensions.click(driver,lnk3);
        CommonExtensions.click(driver,lnk4);
        CommonExtensions.enter(driver,lnk5,email);
        CommonExtensions.displayTable(driver,lnk6);
        CommonExtensions.click(driver,lnk7);
        CommonExtensions.click(driver,lnk8);
        CommonExtensions.displayTable(driver,lnk9);
        CommonExtensions.click(driver,lnk10);
        CommonExtensions.click(driver,lnk11);
        CommonExtensions.click(driver,lnk12);
        CommonExtensions.click(driver,lnk13);
        CommonExtensions.click(driver,lnk14);
    }

}
