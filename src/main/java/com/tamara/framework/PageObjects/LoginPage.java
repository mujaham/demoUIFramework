package com.tamara.framework.PageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage {

        private WebDriver driver;

        // Locators
        private By usernameInput = By.xpath("//input[@name='user-name']");
        private By passwordInput = By.xpath("//input[@name='password']");
        private By loginButton = By.xpath("//input[@id='login-button']");

        // Constructor
        public LoginPage(WebDriver driver) {
            this.driver = driver;
        }

        // Page actions
        public void enterUsername(String username) {
            driver.findElement(usernameInput).sendKeys(username);
        }

        public void enterPassword(String password) {
            driver.findElement(passwordInput).sendKeys(password);
        }

        public void clickLogin() {
            driver.findElement(loginButton).click();
        }

        public void login(String username, String password) {
            enterUsername(username);
            enterPassword(password);
            clickLogin();
        }
}
