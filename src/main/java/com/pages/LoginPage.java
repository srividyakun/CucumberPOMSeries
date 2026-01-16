package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;
    //https://naveenautomationlabs.com/opencart/index.php?route=account/login
    private By emailId = By.id("input-email");
    private By emailPassword = By.id("input-password");
    private By submit = By.xpath("//input[@value = 'Login']");
    private By forgotPasswordLink = By.linkText("Forgotten Password");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isPasswordLinkAvailable() {
        return driver.findElement(forgotPasswordLink).isDisplayed();
    }

    public void enterUsername(String userName) {
        driver.findElement(emailId).sendKeys(userName);
    }

    public void enterPassword(String password) {
        driver.findElement(emailPassword).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(submit).click();
    }

    public AccountPage doLogin(String un, String pw) {
        System.out.println("Entering username and password to Login");
        driver.findElement(emailId).sendKeys(un);
        driver.findElement(emailPassword).sendKeys(pw);
        driver.findElement(submit).click();
        System.out.println("Clicked on Login button");
        return new AccountPage(driver);
    }
}
