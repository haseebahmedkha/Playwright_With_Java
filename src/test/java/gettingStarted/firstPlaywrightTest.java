package gettingStarted;

// Importing required Playwright classes
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class firstPlaywrightTest {

    public static void main(String[] args){

        /**
         * Step 1: Create Playwright instance
         * ---------------------------------
         * This is the entry point for Playwright.
         * All browser actions start from this object.
         */
        Playwright pw = Playwright.create();

        /**
         * Step 2: Select Browser Type
         * --------------------------
         * We can switch browsers easily:
         * pw.chromium(), pw.firefox(), pw.webkit()
         */
        BrowserType browserType = pw.chromium();

        /**
         * Step 3: Launch Browser
         * ---------------------
         * - headless(false) → opens browser visually
         * - channel("chrome") → launches actual Google Chrome
         */
        Browser browser = browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setChannel("chrome")
        );

        /**
         * Step 4: Create a new Page (Tab)
         */
        Page page = browser.newPage();

        /**
         * Step 5: Navigate to URL
         */
        page.navigate("https://playwright.dev/java/docs/intro");

        /**
         * Step 6: Fetch and Print Page Title
         */
        String webTitle = page.title();
        System.out.println(webTitle);

        /**
         * Step 7: Close Resources
         * ----------------------
         * Always close page, browser, and Playwright instance
         * to avoid memory leaks.
         */
        page.close();
        browser.close();
        pw.close();

    }
}
