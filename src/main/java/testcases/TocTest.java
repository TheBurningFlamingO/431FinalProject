package testcases;

import driver.SeleniumDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class TocTest implements ITestCase {

    @Override
    public void runTestCase() throws Exception {
        WebDriver driver = SeleniumDriver.getInstance().getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://docs.godotengine.org/en/stable/classes/class_string.html");
        System.out.println("Now Running Table of Contents Test");

        // Wait for the sidebar link
        System.out.println("\tWaiting for sidebar");
        By methodsBy = By.cssSelector("a.headerlink[href$='#methods']");
        WebElement methodsLink = wait.until(ExpectedConditions.presenceOfElementLocated(methodsBy));
        System.out.println("\tSidebar link found");

        // Once it is clickable try to click it
        System.out.println("\tClicking link");
        Thread.sleep(sleepTime);
        try {
            new Actions(driver).moveToElement(methodsLink).perform(); // Required for element to be interactable
            wait.until(ExpectedConditions.elementToBeClickable(methodsLink)).click();
        } catch (ElementClickInterceptedException | TimeoutException e) {
            System.out.println("\tError navigating to link");
            System.exit(1);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("\tLink clicked");

        System.out.println("\tVerifying...");
        try {
            wait.until(ExpectedConditions.urlContains("#methods"));
            System.out.println("\tTest Case Passed");
            Thread.sleep(verificationTime);
        } catch (Exception e) {
            System.out.println("\tTest Case Failed");
        }
    }

}
