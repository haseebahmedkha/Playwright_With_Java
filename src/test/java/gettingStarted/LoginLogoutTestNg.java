package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginLogoutTestNg {

    @Test(priority = 1)
    public void loginTest(){
        Browser browser = null;
        Page page = null;

        try {
            /**
             * Step 1: Launch Browser
             * ----------------------
             * - Using Chromium browser
             * - headless(false) → visible browser window
             * - slowMo(1000) → slows actions for observation (1 second)
             */
            browser = Playwright.create()
                    .chromium()
                    .launch(new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(1000));

            /**
             * Step 2: Create a new page
             */
            page = browser.newPage();

            /**
             * Step 3: Navigate to Login Page
             */
            page.navigate("https://freelance-learn-automation.vercel.app/login");

            /**
             * Step 4: Validate Page Title
             * ----------------------------
             * - Using TestNG Assertion
             * - Ensure the page title contains "Learn Automation Courses"
             */
            Assert.assertTrue(page.title().contains("Learn Automation Courses"));

            /**
             * Step 5: Interact with Web Elements
             * ----------------------------------
             * Multiple ways to locate elements in Playwright:
             */

            // 1️⃣ By Placeholder (Email)
            page.getByPlaceholder("Enter Email").fill("admin@email.com");

            // 2️⃣ By Placeholder (Password)
            page.getByPlaceholder("Enter Password").fill("admin@123");

            // 3️⃣ By XPath (Login button)
            page.locator("xpath=//button[@type='submit']").click();

            // 4️⃣ By Alt Text
            page.getByAltText("menu");

            // 5️⃣ By Text
            page.getByText("Sign Out");

            /**
             * Step 6: Verify URL after Logout
             */
            Assert.assertTrue(page.url().contains("https://freelance-learn-automation.vercel.app/login"));

            /**
             * Step 7: Wait for demonstration / page settling
             */
            page.waitForTimeout(3000);

        } finally {
            /**
             * Step 8: Close Browser and Page
             * Always executed to ensure cleanup
             */
            page.close();
            browser.close();
        }
    }
}
