package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private Page page;
    private String search= "//input[@name='search']";
    private String searchIcon = "//i[@class='fa fa-search']";
    private String searchPageHeader = "div#content h1";
    private String loginLink = "//a[text()='Login']";
    private String myAccountLink="//a[@title='My Account']";

    public HomePage(Page page){
        this.page = page;
    }

    public String  homePageTitle(){
        String title = page.title();
        System.out.println("Page Title:"+ title);
        return title;
    }
    public String homePageURL(){
        String url= page.url();
        System.out.println("Page url:"+ url);
        return url;
    }
    public String doSearch(String productName){
        page.fill(search, productName);
        page.click(searchIcon);
        String header=page.textContent(searchPageHeader);
        System.out.println("Search Header :"+header);
        return header;
    }

    public LoginPage navigateToLogin(){
        page.click(myAccountLink);
        page.click(loginLink);
        return new LoginPage(page);
    }
}
