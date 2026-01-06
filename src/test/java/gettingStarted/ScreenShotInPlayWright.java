package gettingStarted;

import com.microsoft.playwright.*;
import java.nio.file.Paths;

public class ScreenShotInPlayWright {

    public static void main(String[] args){

        /**
         * Step 1: Launch Chromium Browser
         * - headless(false) → browser opens visibly
         * - slowMo(1000) → slows down actions by 1 second for better observation
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000));

        /**
         * Step 2: Open a new page and navigate to the screenshots documentation
         */
        Page page = browser.newPage();
        page.navigate("https://playwright.dev/java/docs/screenshots");

        /**
         * Step 3: Capture Screenshots
         * 1️⃣ Locator Screenshot → captures only a specific element
         * Uncomment the line below to capture a locator's screenshot:
         */
        // page.locator("xpath=//h1[normalize-space()='Screenshots']")
        //     .screenshot(new Locator.ScreenshotOptions()
        //         .setPath(Paths.get("screenshot1.png")));

        /**
         * 2️⃣ Utility Method for Locator Screenshot
         * - A reusable method from Utilities class to capture screenshot of a specific element
         */
        // Utilities.takeScreenShotOfLocator(page,"xpath=//h1[normalize-space()='Screenshots']","loginButton");

        /**
         * 3️⃣ Full Page Screenshot
         * - Captures the entire webpage
         * - Utilities.captureScreenShot() handles file naming and saving
         */
        Utilities.captureScreenShot(page);

        /**
         * Step 4: Close page and browser
         */
        page.close();
        browser.close();
    }
}
