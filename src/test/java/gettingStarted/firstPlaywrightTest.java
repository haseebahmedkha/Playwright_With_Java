package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class firstPlaywrightTest{
    public static void main(String[] args){

        // A Basic Steps for Launching Browser
        Playwright pw = Playwright.create();
        // we can Change Browsers just pw.browsername
        BrowserType browserType = pw.chromium();
        // it will open a Chrome browser by default its not opening physically
        Browser browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
        Page page = browser.newPage();
        page.navigate("https://playwright.dev/java/docs/intro");
        String webTitle = page.title();
        System.out.println(webTitle);

        // Need to Close this
        page.close();
        browser.close();
        pw.close();



    }

}
