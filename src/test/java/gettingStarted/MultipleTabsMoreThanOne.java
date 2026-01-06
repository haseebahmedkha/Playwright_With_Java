package gettingStarted;

import com.microsoft.playwright.*;
import java.util.List;

public class MultipleTabsMoreThanOne {
    public static void main(String[] args){

        /**
         * Step 1: Launch Chromium Browser
         * - headless(false) → browser opens visibly
         * - slowMo(1000) → slows down actions by 1 second for easier observation
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000));

        /**
         * Step 2: Create a BrowserContext
         * - Context allows multiple tabs (pages) in a single browser session
         */
        BrowserContext context = browser.newContext();

        /**
         * Step 3: Open first tab and navigate to login page
         */
        Page page = context.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        /**
         * Step 4: Locate all social media links
         * - Locator used to find all <a> tags under the social div
         */
        Locator allLinks = page.locator("//div[@class='social']//a");

        /**
         * Step 5: Open all links in new tabs
         * - Loop through each link and click it
         * - Each click opens a new tab in the same context
         */
        for (int i = 0; i < allLinks.count(); i++) {
            allLinks.nth(i).click();
        }

        /**
         * Step 6: Get all open tabs
         * - context.pages() returns a list of all pages (tabs)
         */
        List<Page> allPages = context.pages();

        /**
         * Step 7: Switch to a specific tab (Facebook) and interact
         */
        for (Page p : allPages) {
            String title = p.title();
            if (title.contains("Facebook")) {
                p.bringToFront(); // focus the tab
                p.getByText("email").last().clear();
                p.getByText("email").last().fill("haseebahmed@gmail.com");
                break; // stop once we interact with Facebook tab
            }
        }

        /**
         * Step 8: Go back to main login tab and continue interaction
         */
        page.bringToFront(); // bring original tab to front
        page.getByPlaceholder("Enter Email").fill("hassi@gmail.com");

        /**
         * Step 9: Close browser context and browser
         * - Always clean up to prevent memory leaks
         */
        context.close();
        browser.close();
    }
}
