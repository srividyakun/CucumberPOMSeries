package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class AccountPage {
    private WebDriver driver;
    private By myAccount = By.cssSelector("#content > ul.list-unstyled:nth-of-type(1) li");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getAccountsPageTitle() {
        return driver.getTitle();
    }

    public int listofItemsInAccountSection() {
        int listOfItems = driver.findElements(myAccount).size();
        System.out.println("No of List in Account Section : " + listOfItems);
        return listOfItems;
    }

    public List<String> getAccountsSectionAsList(){
        List<WebElement> accountsList = driver.findElements(myAccount);
        List<String> accountsListText = new ArrayList<>();
        for(WebElement item : accountsList){
           String AccountText = item.getText().trim();
                accountsListText.add(AccountText);
        }
        System.out.println("The List are : "+accountsListText);
        return accountsListText;
    }
}
