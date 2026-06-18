package org.example;

import Utils.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class SpiceJetDemo extends baseClass {

    public static void main(String[] args) throws IOException, InterruptedException {

        // ✅ STEP 0: Launch browser
        invokeBrowser("edge");

        // ✅ CORRECT URL (IMPORTANT)
        driver.get("https://book.spicejet.com/search.aspx");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ✅ STEP 1: FROM CITY
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("ControlGroupSearchView_AvailabilitySearchInputSearchVieworiginStation1_CTXT")
        )).click();

        List<WebElement> fromCities = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//div[@id='dropdownGroup1']//a")
                )
        );

        for (WebElement city : fromCities) {
            if (city.getText().contains("Bengaluru")) {
                city.click();
                System.out.println("✅ From: Bengaluru");
                break;
            }
        }

        screenShot();

        // ✅ STEP 2: TO CITY  ✅ (NO EXTRA WAIT HERE)
        List<WebElement> toCities = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("(//div[@id='dropdownGroup1'])[2]//a")
                )
        );

        for (WebElement city : toCities) {
            if (city.getText().contains("Delhi")) {
                city.click();
                System.out.println("✅ To: Delhi");
                break;
            }
        }

        Thread.sleep(2000);

        // ✅ STEP 3: DATE
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='15']")
        )).click();

        System.out.println("✅ Date Selected");
        screenShot();

        // ✅ STEP 4: PASSENGER
        driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(1000);

        driver.findElement(By.id("hrefIncAdt")).click(); // add adult

        driver.findElement(By.id("btnclosepaxoption")).click();

        System.out.println("✅ Passenger Selected");
        screenShot();

        // ✅ STEP 5: CURRENCY
        WebElement currencyDropdown = driver.findElement(
                By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_DropDownListCurrency")
        );

        Select select = new Select(currencyDropdown);
        select.selectByVisibleText("USD");

        System.out.println("✅ Currency Selected");
        screenShot();

        // ✅ STEP 6: CHECKBOX
        driver.findElement(
                By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_SeniorCitizen")
        ).click();

        System.out.println("✅ Checkbox Selected");
        screenShot();

        // ✅ STEP 7: SEARCH BUTTON
        driver.findElement(
                By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_ButtonSubmit")
        ).click();

        System.out.println("✅ Search button clicked");
        screenShot();

        // ✅ FINAL
        System.out.println("🎉 FULL FLOW EXECUTED SUCCESSFULLY");

        Thread.sleep(5000);
        closeBrowser();
    }
}
