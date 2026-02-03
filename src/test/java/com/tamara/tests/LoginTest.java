package com.tamara.tests;

import com.tamara.framework.BaseTest;
import com.tamara.framework.PageObjects.LoginPage;
import com.tamara.framework.Utils.ConfigReader;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
        public void testValidLogin() {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
        }
    }
