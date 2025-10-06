package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    @Test (priority = 1)
    public void loginPageNavigation(){
     loginPage=homePage.navigateToLogin();
     String actualLoginPageTitle=loginPage.getLoginPageTitle();
     System.out.println("Page Title :"+actualLoginPageTitle);
        Assert.assertEquals(actualLoginPageTitle, Constants.LOGIN_PAGE_TITLE);
    }

    @Test (priority = 2)
    public void loginTest(){
        Assert.assertTrue(loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim()));
    }


}
