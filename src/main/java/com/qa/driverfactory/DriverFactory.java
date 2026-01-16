package com.qa.driverfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class DriverFactory {

    private WebDriver driver;
    private static ThreadLocal<WebDriver> tldriver = new ThreadLocal<>();

    public WebDriver init_driver(String browser) {
        if (browser.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            tldriver.set(new ChromeDriver());
        } else if (browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            tldriver.set(new FirefoxDriver());
        } else if (browser.equals("safari")) {
            WebDriverManager.edgedriver().setup();
            tldriver.set(new SafariDriver());
        }else {
            System.out.println("Browser is not known..");
        }
        getDriver().manage().deleteAllCookies();
        getDriver().manage().window().maximize();
        return getDriver();

    }

    public static synchronized WebDriver getDriver() {
        return tldriver.get();
    }
}
