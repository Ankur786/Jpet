package TestNG;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Log4JDemo {
    // Logger initialize karne ki standard line (org.apache.logging.log4j package se)
    private static final Logger log = LogManager.getLogger(Log4JDemo.class);

    public static void main(String[] args) {

        log.info("============= TEST EXECUTION STARTED =============");


        try {
            log.info("Chrome Driver initialize ho raha hai...");
            WebDriver driver = new EdgeDriver();
            log.info("Browser successfully open ho gaya.");

            log.info("Target website open ki ja rahi hai...");
            driver.get("https://www.google.com");
            log.info("Website successfully khul gayi. Title hai: " + driver.getTitle());

            log.info("Browser ko band kiya ja raha hai...");
            driver.quit();
            log.info("Browser closed successfully.");

        } catch (Exception e) {
            log.error("Test execution ke beech mein ERROR aayi: ", e);
        }

        log.info("============= TEST EXECUTION FINISHED =============");
    }
}