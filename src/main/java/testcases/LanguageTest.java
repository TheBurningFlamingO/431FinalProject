package testcases;

import driver.SeleniumDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LanguageTest implements ITestCase {

    @Override
    public void runTestCase() throws Exception {
        WebDriver driver = SeleniumDriver.getInstance().getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://docs.godotengine.org/en/stable/");
        System.out.println("Now Running Language Swapping Test");

        // Wait for page to load and checks we are on English page.
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        wait.until(ExpectedConditions.urlContains("/en/"));
        System.out.println("\tLoaded docs page (English)");

        // Open the "Read the Docs" version/language menu (bottom-left button).
        By rtdMenuButton = By.cssSelector("span.rst-current-version");
        WebElement menuButton = wait.until(ExpectedConditions.elementToBeClickable(rtdMenuButton));

        menuButton.click();
        System.out.println("\tOpened 'Read the Docs' menu");
        Thread.sleep(sleepTime);

        // Switch to French.
        By frenchLink = By.xpath(
                "//*[contains(@class,'rst-other-versions')]//a[contains(@href,'/fr/') or contains(translate(.,'FRENCH','French'),'french')]"
        );

        System.out.println("\tSwitching language to French...");
        WebElement fr = wait.until(ExpectedConditions.elementToBeClickable(frenchLink));
        fr.click();

        // Wait until the page refreshes and verify it is French.
        wait.until(ExpectedConditions.urlContains("/fr/"));
        System.out.println("\tPage refreshed to French URL");
        System.out.println("\tValidating...");
        Thread.sleep(sleepTime);

        // Validates French in HTML language should be set.
        wait.until(ExpectedConditions.attributeContains(By.tagName("html"), "lang", "fr"));
        System.out.println("\tNow in French");

        // Open the menu again (now on French page).
        WebElement menuButton2 = wait.until(ExpectedConditions.elementToBeClickable(rtdMenuButton));
        menuButton2.click();
        System.out.println("\tOpened 'Read the Docs' menu again");
        Thread.sleep(sleepTime + sleepTime);

        // Switch back to English.
        By englishLink = By.xpath(
                "//*[contains(@class,'rst-other-versions')]//a[contains(@href,'/en/') or contains(translate(.,'ENGLISH','english'),'english')]"
        );

        System.out.println("\tSwitching language back to English...");
        WebElement en = wait.until(ExpectedConditions.elementToBeClickable(englishLink));
        en.click();

        // Wait until the page refreshes and verify that it's back to English.
        wait.until(ExpectedConditions.urlContains("/en/"));
        System.out.println("\tPage refreshed to English URL");
        System.out.println("\tValidating...");
        wait.until(ExpectedConditions.attributeContains(By.tagName("html"), "lang", "en"));

        // Test case passed.
        System.out.println("\tNow in English");
        System.out.println("\tTest Case Passed");

        Thread.sleep(verificationTime);
    }
}