package gettingStarted;

// Importing Playwright browser classes
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

// Importing TestNG assertion for validation
import org.testng.Assert;

public class JsAlerts {

    public static void main(String[] args){

        /**
         * Step 1: Launch Browser
         * ---------------------
         * - Using Chromium browser
         * - headless(false) → visible browser execution
         * - slowMo(1000) → slows execution for better observation
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000));

        /**
         * Step 2: Create new page instance
         */
        Page page = browser.newPage();

        /**
         * Step 3: Navigate to JavaScript Alerts demo page
         */
        page.navigate("https://the-internet.herokuapp.com/javascript_alerts");

        /**
         * ==============================
         * Handling JavaScript Alert Box
         * ==============================
         * - Listens for alert dialog
         * - Validates alert message
         * - Accepts the alert
         */
//        page.onDialog(dialog -> {
//            String actualResult = dialog.message();
//            Assert.assertTrue(actualResult.contains("I am a JS Alert"));
//            dialog.accept();
//        });
//        page.locator("xpath=//button[@onclick='jsAlert()']").click();

        /**
         * =================================
         * Handling JavaScript Confirm Alert
         * =================================
         * - Captures confirmation dialog
         * - Validates alert message
         * - Accepts or dismisses alert
         */
//        page.onDialog(dialog -> {
//            String actualResult = dialog.message();
//            Assert.assertTrue(actualResult.contains("I am a JS Confirm"));
//            // Accept (OK button)
//            dialog.accept();
//            // Dismiss (Cancel button)
//            // dialog.dismiss();
//        });
//        page.locator("xpath=//button[@onclick='jsConfirm()']").click();

        /**
         * ===============================
         * Handling JavaScript Prompt Alert
         * ===============================
         * - Captures prompt dialog
         * - Validates alert message
         * - Sends input text to prompt
         * - Accepts or dismisses alert
         */
        page.onDialog(dialog -> {
            String actualResult = dialog.message();
            Assert.assertTrue(actualResult.contains("I am a JS prompt"));
            // Accept prompt with input value
            dialog.accept("haseeb ahmed");
            // Dismiss prompt
            // dialog.dismiss();
        });

        // Trigger JS Prompt alert
        page.locator("//button[@onclick='jsPrompt()']").click();

        /**
         * Step 4: Close browser resources
         */
        page.close();
        browser.close();

    }
}
