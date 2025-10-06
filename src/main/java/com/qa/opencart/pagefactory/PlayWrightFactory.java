package com.qa.opencart.pagefactory;

import com.microsoft.playwright.*;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Properties;

public class PlayWrightFactory {

    // Instance variables
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private Properties prop;

    // ThreadLocal variables for parallel execution
    private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> tlContext = new ThreadLocal<>();
    private static ThreadLocal<Page> tlPage = new ThreadLocal<>();

    // Getters for ThreadLocal variables
    public static Playwright getPlayWright() {
        return tlPlaywright.get();
    }

    public static Browser getBrowser() {
        return tlBrowser.get();
    }

    public static BrowserContext getContext() {
        return tlContext.get();
    }

    public static Page getPage() {
        return tlPage.get();
    }

    /**
     * Initialize the browser based on the config property (e.g., Chromium/Safari)
     */
    public Page initBrowser(Properties prop) {
        String browserName = prop.getProperty("browser").trim();
        System.out.println("Browser name is: " + browserName);

        playwright = Playwright.create();
        tlPlaywright.set(playwright);

        switch (browserName.toLowerCase()) {
            case "chromium":
                tlBrowser.set(playwright.chromium()
                        .launch(new BrowserType.LaunchOptions().setHeadless(false)));
                break;
            case "safari":
                tlBrowser.set(playwright.webkit()
                        .launch(new BrowserType.LaunchOptions().setHeadless(false)));
                break;
            case "firefox":
                tlBrowser.set(playwright.firefox()
                        .launch(new BrowserType.LaunchOptions().setHeadless(false)));
                break;
            default:
                System.out.println("Please pass the correct browser name: chromium/safari/firefox");
                break;
        }

        tlContext.set(getBrowser().newContext());
        tlPage.set(getContext().newPage());

        getPage().navigate(prop.getProperty("url").trim());
        return getPage();
    }

    /**
     * Initialize properties from config file
     */
    public Properties init_prop() {
        prop = new Properties();
        try {
            FileInputStream ip = new FileInputStream("./src/test/resources/config.properties");
            prop.load(ip);
        } catch (FileNotFoundException e) {
            System.out.println("Config file not found!");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Failed to load config file!");
            e.printStackTrace();
        }
        return prop;
    }

    /**
     * Capture screenshot (returns Base64 string)
     */
    public static String takeScreenshot() {
        String path = System.getProperty("user.dir") + "/screenshot/" + System.currentTimeMillis() + ".png";
        byte[] buffer = getPage().screenshot(
                new Page.ScreenshotOptions()
                        .setPath(Paths.get(path))
                        .setFullPage(true));

        String base64Path = Base64.getEncoder().encodeToString(buffer);
        return base64Path;
    }
}