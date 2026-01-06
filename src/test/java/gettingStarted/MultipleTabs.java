package gettingStarted;

import com.microsoft.playwright.*;

public class MultipleTabs {

    public static void main(String[] args){

        /**
         * Step 1: Launch Browser
         * ----------------------
         * - Using Chromium browser
         * - headless(false) → visible browser window
         * - slowMo(1000) → slows actions for observation (1 second)
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000));

        /**
         * Step 2: Create a new browser context
         * - Context allows multiple tabs (pages) within a single browser session
         */
        BrowserContext context = browser.newContext();

        /**
         * Step 3: Open first tab
         */
        Page page = context.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        /**
         * Step 4: Open a new tab on user interaction
         * - Using waitForPage callback to wait until a new page opens after click
         */
        Page newpage = context.waitForPage(() -> {
            page.locator("//div[@class='container-child']//a[4]//*[name()='svg']//*[name()='path' and contains(@d,'M353.701,0')]").click();
        });

        /**
         * Step 5: Interact with elements on the new tab
         */
        newpage.getByText("email").last().fill("Haseebahmed");

        /**
         * Step 6: Debugging
         * - pause() allows you to inspect and debug the current tab in Playwright Inspector
         */
        newpage.pause();

        /**
         * Step 7: Switching between tabs
         * - bringToFront() brings the selected tab to focus
         */
        page.bringToFront();  // switch back to first tab
        newpage.bringToFront(); // switch to second tab
        page.bringToFront();  // back to first tab

        /**
         * Step 8: Closing tabs and context
         */
        newpage.close();
        page.close();
        context.close();
        browser.close();
    }
}
