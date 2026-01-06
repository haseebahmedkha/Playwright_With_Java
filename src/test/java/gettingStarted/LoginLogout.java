package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class LoginLogout {
    public static void main(String[] args){

        Browser browser = null;
        Page page = null;

        try {
            /**
             * Step 1: Launch Browser
             * ----------------------
             * - Using Chromium browser
             * - headless(false) → visible browser
             * - slowMo(1000) → slows actions by 1 second to observe execution
             */
            browser = Playwright.create()
                    .chromium()
                    .launch(new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(1000));

            /**
             * Step 2: Create new page instance
             */
            page = browser.newPage();

            /**
             * Step 3: Navigate to Login page
             */
            page.navigate("https://freelance-learn-automation.vercel.app/login");

            /**
             * Step 4: Verify page title
             */
            PlaywrightAssertions.assertThat(page).hasTitle("Learn Automation Courses");

            /**
             * ===========================
             * Step 5: Interact with Elements
             * ===========================
             * Multiple ways to locate elements in Playwright:
             */

            // 1️⃣ Get element by placeholder and fill email
            page.getByPlaceholder("Enter Email").fill("admin@email.com");

            // 2️⃣ Get element by placeholder and fill password
            page.getByPlaceholder("Enter Password").fill("admin@123");

            // 3️⃣ Click login button by xpath
            page.locator("xpath=//button[@type='submit']").click();

            // 4️⃣ Additional locator examples (for learning)
            page.getByAltText("menu"); // get by alt text
            page.getByText("Sign Out"); // get by text

            /**
             * Step 6: Verify Logout URL
             * - After signing out, ensure URL matches login page
             */
            PlaywrightAssertions.assertThat(page).hasURL("https://freelance-learn-automation.vercel.app/login");

            /**
             * Step 7: Wait for page to settle (demo purposes)
             */
            page.waitForTimeout(3000);

        }
        // Always executed to close browser & page safely
        finally {
            page.close();
            browser.close();
        }

    }
}
