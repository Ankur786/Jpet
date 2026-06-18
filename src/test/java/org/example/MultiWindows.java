package org.example;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Utils.baseClass;

public class MultiWindows extends baseClass {

    public static void main(String[] args) throws InterruptedException {
        invokeBrowser("chrome");
        driver.get("https://accounts.google.com/");
        System.out.println("Parent Title: " + driver.getTitle());

        // STEP 1: Click Help
        WebElement helplnk = driver.findElement(By.linkText("Help"));
        helplnk.click();

        // Get windows
        Set<String> ids = driver.getWindowHandles();
        Iterator<String> it = ids.iterator();

        String parent = it.next();     // parent
        String helpWindow = it.next(); // child (Help)
        Thread.sleep(2000);

        // Switch to Help window
        driver.switchTo().window(helpWindow);
        System.out.println("Help Title: " + driver.getTitle());
        Thread.sleep(2000);

        // Close Help window
        driver.close();

        // Switch back to parent
        driver.switchTo().window(parent);
        System.out.println("Back to Parent: " + driver.getTitle());
        Thread.sleep(2000);

        // STEP 2: Click Privacy
        WebElement privacylnk = driver.findElement(By.linkText("Privacy"));
        privacylnk.click();

        // Get windows again
        Set<String> ids2 = driver.getWindowHandles();
        Iterator<String> it2 = ids2.iterator();

        String parent2 = it2.next();        // parent again
        String privacyWindow = it2.next();  // child (Privacy)
        Thread.sleep(2000);

        // Switch to Privacy window
        driver.switchTo().window(privacyWindow);
        System.out.println("Privacy Title: " + driver.getTitle());
        Thread.sleep(2000);
        // Close Privacy window
        driver.close();

        // Back to parent
        driver.switchTo().window(parent2);
        System.out.println("Final Parent: " + driver.getTitle());

        // Step 3 : Switch to Terms
        WebElement termsLnk = driver.findElement(By.linkText("Terms"));
        termsLnk.click();

        Set<String> ids3 = driver.getWindowHandles();
        Iterator<String> it3 = ids3.iterator();

        String parent3 = it3.next();
        String TermsWindow = it3.next();

        driver.switchTo().window(TermsWindow);
        System.out.println("Terms Title" + driver.getTitle());
        Thread.sleep(2000);
        driver.close();

        // Back to parent
        driver.switchTo().window(parent3);
        System.out.println("Final Parent: " + driver.getTitle());


        closeBrowser();
    }
}