package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.net.URL;

public class SeleniumDriver {
    private static SeleniumDriver seleniumDriver = new SeleniumDriver();
    private static ChromeDriver driver;

    private SeleniumDriver()  {
        // Load chromedriver.exe from resources
        String driverResource = "/drivers/chromedriver.exe";

        // Load driver from resource folder
        URL res = getClass().getResource(driverResource);
        if (res == null) {
            throw new IllegalStateException("Chromedriver not found in resources!");
        }

        // Convert the resource URL to a file path
        String driverPath = "";
        try {
            File driverFile = new File(res.toURI());
            driverPath = driverFile.getAbsolutePath();
        } catch (Exception e) {
            System.out.println("Chromedriver not found in resources!");
            System.exit(1);
        }

        // Register it with Selenium
        System.setProperty("webdriver.chrome.driver", driverPath);
        driver = new ChromeDriver();
    }

    public static SeleniumDriver getInstance() {return seleniumDriver;}
    public ChromeDriver getDriver() {return driver;}

    public void tearDown() {
        driver.quit();
    }
}
