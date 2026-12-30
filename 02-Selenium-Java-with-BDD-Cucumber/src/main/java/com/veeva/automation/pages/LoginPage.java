package com.veeva.automation.pages;

import com.veeva.automation.basepage.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

   private final By username = By.xpath("//input[@type='email' or @data-qa='login-email']");
   private final By password = By.xpath("//input[@type='password' or @data-qa='login-email']");
   private final By loginbtn = By.xpath("//button[@type='submit' and @data-qa='login-button']");


   public void enterUsername(String userName) {
       sendText(username, userName);
   }

   public void enterPassword(String passWord) {
       sendText(password, passWord);
   }

   public void buttonClick() {
       click(loginbtn);
   }


   public void login(String Username, String PassWord) {
       enterPassword(Username);
       enterPassword(PassWord);
       buttonClick();

   }

}
