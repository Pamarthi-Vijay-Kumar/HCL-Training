package levels;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Level1 {
    private WebDriver driver;
    public Level1(WebDriver driver){
        this.driver=driver;
    }
    private By txtuser=By.id("username");
    private By txtpass=By.id("password");
    private By logbtn=By.cssSelector("#loginBtn");
    private By head=By.tagName("h1");
    private By stdnav=By.linkText("Students");
    private By reports=By.partialLinkText("Repo");
    private By stdname=By.name("studentName");
    private By stdsearch=By.xpath("//input[@id='studentSearch']");
    private By searBtn=By.id("searchBtn");

    public String performInteractons(String uname,String pass,String sname,String srch ){
        CommonExtensions.enter(driver,txtuser,uname);
        CommonExtensions.enter(driver,txtpass,pass);
        CommonExtensions.click(driver,logbtn);
        String str=CommonExtensions.print(driver,head);
        CommonExtensions.click(driver,stdnav);
        CommonExtensions.click(driver,reports);
        CommonExtensions.enter(driver,stdname,sname);
        CommonExtensions.enter(driver,stdsearch,srch);
        CommonExtensions.click(driver,searBtn);
        return str;
    }
}
