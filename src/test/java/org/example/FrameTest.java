package org.example;
import org.openqa.selenium.By;
import Utils.baseClass;

public class FrameTest extends baseClass{

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        invokeBrowser("edge");
        driver.navigate().to("file:///C:/Users/AN20695569/IdeaProjects/MavenDemo/src/test/java/org/example/demo.html");
        //t1
        driver.findElement(By.id("t1")).sendKeys("testing");


        //switch to a frame
        driver.switchTo().frame(0);
        driver.findElement(By.id("t2")).sendKeys("automation");
        driver.findElement(By.id("t3")).sendKeys("selenium");

        driver.switchTo().defaultContent();//main window
        Thread.sleep(2000);
        driver.findElement(By.id("t1")).clear();
        driver.findElement(By.id("t1")).sendKeys("Frame demo");

        //close browser
        closeBrowser();



    }

}