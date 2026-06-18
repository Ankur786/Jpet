package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

public class TakingInputFromUser {
    public static WebDriver launchBrowser(String name){
        WebDriver driver = null;
        if(name.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        }
        else if(name.equalsIgnoreCase("edge")){
            driver = new EdgeDriver();
        }
        else if(name.equalsIgnoreCase("firefox")){
            driver = new FirefoxDriver();
        }
        else if(name.equalsIgnoreCase("explorer")){
            driver = new InternetExplorerDriver();
        }
        else{
            System.out.println("Invalid Browser Name");
        }
        return driver;
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Enter your Browser Name here");
        Scanner sc = new Scanner(System.in);
        String browser = sc.nextLine();

        WebDriver driver = launchBrowser(browser);
        if(driver != null) {
            driver.manage().window().maximize();
            driver.navigate().to("https://www.google.com");
            Thread.sleep(2000);

            WebElement search = driver.findElement(By.name("q"));
            search.sendKeys("Practice Page");
            Thread.sleep(2000);

            driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
            List<WebElement> Radios = driver.findElements(By.xpath("//input[@name='radioButton']"));
            for(int i = 0; i < Radios.size(); i++){
                Radios.get(i).click();
                System.out.println("Radio Button " + (i + 1) + " clicked");
                Thread.sleep(1000);
            }
//            driver.findElement(By.linkText("Get Shortlisted by Recruiters - Take QA Skill Assessments on TechSmartHire")).click();
//            Thread.sleep(2000);
        }
        sc.close();

    }
}
