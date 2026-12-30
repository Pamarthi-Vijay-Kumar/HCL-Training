package tests;

import config.Configuration;
import levels.Level1;
import levels.Level2;
import levels.Level3;
import levels.Level4;
import org.testng.annotations.Test;

public class Levels extends Configuration {
    @Test(priority = 0)
    public void level1test(){
        Level1 l1=new Level1(driver);
        System.out.println(l1.performInteractons("Vijay","PASSWORD","Dhanush","Dhanush"));
    }

    @Test(priority = 1)
    public void level2test(){
        Level2 l2=new Level2(driver);
        l2.performOperations("23CSE001","vijay@gmail.com","23761A05B0");
    }

    @Test(priority = 2)
    public void level3test(){
        Level3 l3=new Level3(driver);
        l3.performLevel3("pamarthivijay90@gmail.com");
    }

    @Test(priority = 3)
    public void level4test(){
        Level4 l4=new Level4(driver);
        l4.performOperations("23761A0571");
    }
}
