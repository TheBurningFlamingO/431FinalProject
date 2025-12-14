package testcases;

import driver.SeleniumDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class SearchTest implements ITestCase {

    @Override
    public void runTestCase() throws Exception {
        WebDriver driver = SeleniumDriver.getInstance().getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://docs.godotengine.org/en/stable/");
        System.out.println("Now Running Search Bar Test");

        // Search for "String"
        By searchInput = By.cssSelector("input[name='q']");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear();
        input.sendKeys("String");
        Thread.sleep(sleepTime);
        System.out.println("\tTyped 'Search'");
        input.sendKeys(Keys.ENTER);
        System.out.println("\tPressed 'Enter'");

        // Wait for search results area to appear
        By resultsContainer = By.id("search-results");
        wait.until(ExpectedConditions.presenceOfElementLocated(resultsContainer));
        System.out.println("\tSearch area found");

        // Wait until the specific result link exists
        By stringClassLink = By.xpath(
                "//*[@id='search-results']//a[contains(@href,'class_string.html')]"
        );
        System.out.println("\tWaiting until link is found");
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(stringClassLink));
        System.out.println("\tLink found");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(link)).click();
        } catch (ElementClickInterceptedException | TimeoutException e) {
            System.out.println("\tError navigating to link");
            System.exit(1);
        }
        System.out.println("\tNavigating to page...");
        System.out.println("\tValidating...");

        // Assert we reached the class page
        wait.until(ExpectedConditions.urlContains("class_string"));
        if (!driver.getCurrentUrl().contains("class_string")) {
            System.out.println("\tTest Case failed");
            throw new AssertionError("Did not navigate to String class page. URL: " + driver.getCurrentUrl());
        }

        System.out.println("\tTest Case Passed");
        Thread.sleep(verificationTime);
    }
}
