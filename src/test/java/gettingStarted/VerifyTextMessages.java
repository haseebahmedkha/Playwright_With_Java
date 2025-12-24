package gettingStarted;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class VerifyTextMessages {

    // using TestNG
    @Test
    public void verifyTextMessagesWithoutPuttingCredentials(){
        // Set Browser
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        // Set Page
        Page page = browser.newPage();
        // Navigate to the URL
        String URL = "https://freelance-learn-automation.vercel.app/login";
        page.navigate(URL);

        // Verify text Locator when clicking on submit Button without enter credentials
        String expectedResult = "Email and Password is required";
        page.locator(".submit-btn").click();
        String actualResult = page.locator(".errorMessage").textContent();
        // Assertion
        Assert.assertEquals(expectedResult,actualResult,"Actual and Expected Result Do not matched");

        // closing browser and page
        page.close();
        browser.close();





    }

    @Test
    public void verifyTextMessagesWithoutGivingPassword(){
        // Set Browser
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        // Set Page
        Page page = browser.newPage();
        // Navigate to the URL
        String URL = "https://freelance-learn-automation.vercel.app/login";
        page.navigate(URL);

        // Verify text Locator when clicking on submit Button without enter credentials
        String expectedResult = "Password is required";
        page.locator("#email1").fill("haseeb@gmail.com");
        page.locator(".submit-btn").click();
        String actualResult = page.locator(".errorMessage").textContent();
        // Assertion
        Assert.assertEquals(expectedResult,actualResult,"Actual and Expected Result Do not matched");

        // closing browser and page
        page.close();
        browser.close();

    }

    @Test
    public void verifyTextMessagesWithoutGivingEmail(){
        // Set Browser
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        // Set Page
        Page page = browser.newPage();
        // Navigate to the URL
        String URL = "https://freelance-learn-automation.vercel.app/login";
        page.navigate(URL);

        // Verify text Locator when clicking on submit Button without enter credentials
        String expectedResult = "Email is required";
        page.locator("#password1").fill("haseeb@gmail.com");
        page.locator(".submit-btn").click();
        String actualResult = page.locator(".errorMessage").textContent();
        // Assertion
        Assert.assertEquals(expectedResult,actualResult,"Actual and Expected Result Do not matched");

        // closing browser and page
        page.close();
        browser.close();

    }

}
