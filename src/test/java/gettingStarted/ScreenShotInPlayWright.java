package gettingStarted;

import com.microsoft.playwright.*;

import java.nio.file.Paths;

public class ScreenShotInPlayWright {

    public static void main(String[] args){
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        Page page = browser.newPage();
        page.navigate("https://playwright.dev/java/docs/screenshots");

        // Direct Method to get a Locator ScreenShot
        //page.locator("xpath=//h1[normalize-space()='Screenshots']").screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("screenshot1.png")));

        // A Method which calls to Capture a locator
        //Utilities.takeScreenShotOfLocator(page,"xpath=//h1[normalize-space()='Screenshots']","loginButton");

        // A Method which calls to Capture a Screenshot of a Whole
        Utilities.captureScreenShot(page);

        page.close();
        browser.close();


    }
}
