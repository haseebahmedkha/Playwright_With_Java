package gettingStarted;

// Importing Playwright core classes
import com.microsoft.playwright.*;

import java.util.List;
import java.util.regex.Pattern;

public class Iframes {

    public static void main(String[] args){

        /**
         * Step 1: Launch Browser
         * ---------------------
         * - Using Chromium browser
         * - headless(false) → opens browser in visible mode
         * - slowMo(1000) → slows down actions for better visibility
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000));

        /**
         * Step 2: Open a new browser page
         */
        Page page = browser.newPage();

        /**
         * Step 3: Navigate to RedBus application
         */
        page.navigate("https://www.redbus.in/");

        /**
         * Step 4: Open Login modal
         * -----------------------
         * Clicking Account → Login to load iframe-based login form
         */
        page.locator("//button[@aria-label='Account']").click();
        page.locator("//button[@aria-label='Log in']").click();

        /**
         * Step 5: Fetch all available frames
         * ----------------------------------
         * Useful for debugging and understanding iframe count
         */
        List<Frame> allFrames = page.frames();
        System.out.println("Total # of iFrames: " + allFrames);

        /**
         * Method 1: Handling iframe using frameLocator()
         * ----------------------------------------------
         * Best practice when iframe is nested inside a parent element
         */
        page.frameLocator("//div[@aria-label='Login to get exciting offers']")
                .locator("//input[@type='text']")
                .fill("haseeb ahmed");

        /**
         * Method 2: Handling iframe using frameByUrl()
         * --------------------------------------------
         * Useful when iframe URL contains identifiable text or pattern
         */
        Frame frame = page.frameByUrl(Pattern.compile(".*login.*"));
        frame.locator("").fill("haseeeb");

        /**
         * Step 6: Close browser resources
         */
        page.close();
        browser.close();

    }
}
