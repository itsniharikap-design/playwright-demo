package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;
    private String emailID="//input[@placeholder='E-Mail Address']";
    private String password="//input[@placeholder='Password']";
    private String loginCta="//input[@value='Login']";
    private String forgetPaswrdlink="(//a[text()='Forgotten Password'])[1]";
    private String logoutLink = "(//a[text()='Logout'])[2]";

    public LoginPage(Page page){
        this.page = page;
    }
    public String getLoginPageTitle(){
        return page.title();
    }

    public boolean isforgetPassword(){
        return page.isVisible(forgetPaswrdlink);
    }
    public Boolean doLogin(String username, String userpassword){
        System.out.println("Login credentials: " + username + " : " + userpassword);

        page.fill(emailID, username);          // ✅ use variable, not string
        page.fill(password, userpassword);     // ✅ use variable, not string
        page.click(loginCta);

        if (page.isVisible(logoutLink)) {
            System.out.println("✅ User is successfully logged in...");
            return true;
        }

        System.out.println("❌ Login failed — Logout link not visible.");
        return false;
    }
}
