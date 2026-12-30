package levels;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Level2 {
    private WebDriver driver;
    public Level2(WebDriver driver){
        this.driver=driver;
    }
    private By lnksearch=By.cssSelector("#studentSearch");
    private By addstd=By.cssSelector("button.action-btn[id=addStudentBtn]");
    private By allinput=By.cssSelector("input");
    private By lnkemail=By.cssSelector("input[id='studentEmail'][name='studentEmail']");
    private By savestd=By.cssSelector("#saveStudentBtn");
    private By allnav=By.cssSelector("a");
    private By nametype=By.cssSelector("input[name='rollNumber'][type='text']");
    private By searBtn=By.id("searchBtn");

    public void performOperations(String search,String email,String roll){
        CommonExtensions.enter(driver,lnksearch,search);
        CommonExtensions.click(driver,searBtn);
        CommonExtensions.click(driver,addstd);
        List<WebElement> l1= CommonExtensions.list(driver,allinput);
        CommonExtensions.enter(driver,lnkemail,email);
        CommonExtensions.click(driver,savestd);
        List<WebElement> l2=CommonExtensions.list(driver,allnav);
        CommonExtensions.enter(driver,nametype,roll);
        CommonExtensions.Display(l1);
        System.out.println(l1.size());
        CommonExtensions.Display(l2);
    }
}
