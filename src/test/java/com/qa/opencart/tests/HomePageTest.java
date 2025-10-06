package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.Constants;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void homeTitleTest(){
       String actualTitle= homePage.homePageTitle();
        Assert.assertEquals(actualTitle, Constants.HOME_PAGE_TITLE);
    }

    @Test
    public void homeUrlTest(){
        String actualUrl= homePage.homePageURL();
        Assert.assertEquals(actualUrl, prop.getProperty("url"));
    }
    @DataProvider
    public Object[][] getProductData(){
    return new Object[][]{
            {"Macbook"},
            {"iMac"},
            {"Samsung"}
    };

    }

    @Test(dataProvider = "getProductData")
    public void searchTest(String productName){
        String actualSearch= homePage.doSearch(productName);
        Assert.assertEquals(actualSearch,"Search - "+productName);
    }

}
