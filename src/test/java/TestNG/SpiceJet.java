package TestNG;
import Utils.baseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;

import javax.swing.*;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
public class SpiceJet extends baseClass {
    WebDriverWait wait;
    @BeforeClass
    public void LaunchingBrowser() {
        invokeBrowser("chrome");
        driver.get("https://book.spicejet.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    @Test(description = "Testing SpiceJet From and TO part")
    public void DestinationTest() throws IOException {
        // ✅ FROM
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
                System.out.println("From: Bengaluru");
                break;
            }
        }
        screenShot();
        // ✅ TO
        List<WebElement> toCities = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("(//div[@id='dropdownGroup1'])[2]//a")
                )
        );

        for (WebElement city : toCities) {
            if (city.getText().contains("Delhi")) {
                city.click();
                System.out.println("To: Delhi");
                break;
            }
        }
        screenShot();
//        we have to select bodyTag to close the date section
        Actions action = new Actions(driver);
        WebElement passengerBox = driver.findElement(By.id("divpaxinfo"));
        action.moveToElement(passengerBox).click().perform();
        // ✅ PASSENGER
        wait.until(ExpectedConditions.elementToBeClickable
                (By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_DropDownListPassengerType_ADT"))).click();
        System.out.println("Passenger Selected");
        screenShot();
        // ✅ CURRENCY
        WebElement currencyDropdown = driver.findElement(
                By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_DropDownListCurrency")
        );
        Select select = new Select(currencyDropdown);
        select.selectByVisibleText("USD");
        System.out.println("Currency Selected");
        screenShot();
        // ✅ CHECKBOX
        WebElement checkbox = driver.findElement(
                By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_SeniorCitizen")
        );
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
        System.out.println("Checkbox Selected");
        screenShot();
        // ✅ SEARCH BUTTON
        driver.findElement(
                By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_ButtonSubmit")
        ).click();

        System.out.println("Search button clicked");
        screenShot();
    }
    @AfterClass
    public void ClosingBrowser() throws InterruptedException {
        closeBrowser();
    }
}