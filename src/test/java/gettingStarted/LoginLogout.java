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
            // useslowmo = to capture Element after 1 second if playwright moves fast
            browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
            page = browser.newPage();
            page.navigate("https://freelance-learn-automation.vercel.app/login");
            PlaywrightAssertions.assertThat(page).hasTitle("Learn Automation Courses");

            // *********** how to get locators with Different ways ****************

            // Interactions with Web Elements

            // get by ID
            //page.locator("#email1").fill("haseebahmed@gmail.com");

            // get by xpath
            //page.locator("xpath=//input[@id='email1']").fill("haseebahmed@gmail.com");

            // get by CSS Selector
            //page.locator("css=#email1").fill("haseebahmed@gmail.com");

            // get by PlaceHolder
            page.getByPlaceholder("Enter Email").fill("admin@email.com");

            // get by PlaceHolder like Password
            page.getByPlaceholder("Enter Password").fill("admin@123");

            // get by Text
            page.locator("xpath=//button[@type='submit']").click();

            // get by alt
            page.getByAltText("menu");

            // get by text
            page.getByText("Sign Out");

            // verify the url when logout
            PlaywrightAssertions.assertThat(page).hasURL("https://freelance-learn-automation.vercel.app/login");


            // for wait
            page.waitForTimeout(3000);
        }
        // Always Execute
        finally {
            page.close();
            browser.close();
        }



    }
}
