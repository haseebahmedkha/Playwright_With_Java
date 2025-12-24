package gettingStarted;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import javax.naming.Context;
import java.nio.file.Paths;

public class TracingForDebugging {

    @Test
    public void TestForTracing(){
        Browser browser = null;
        BrowserContext context = null;
        Page page = null;
        try {
            browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
            // for tracing you can Define BrowserContext
            context = browser.newContext();

            // Start your Tracing before starting Testing
            context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setScreenshots(true).setSources(true));
            page = context.newPage();
            // Navigate to the site
            page.navigate("https://freelance-learn-automation.vercel.app/login");
            // For Title Validation
            Assert.assertTrue(page.title().contains("Learn Automation Courses"));

            // Insert Test Data Into Filed
            page.getByPlaceholder("Enter Email").fill("admin@email.com");
            page.getByPlaceholder("Enter Password").fill("admin@123");
            page.getByText("Signin").last().click();

            // into Home
            page.getByAltText("menu").click();
            page.getByText("Sign out").click();

            // validate Url of a login Page
            Assert.assertTrue(page.url().contains("https://freelance-learn-automation.vercel.app/login"));
        }

        // this block Executes
        finally {
            // Stop the tracing and set the path where we can store the zip file
            context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("Tracing.zip")));

            // there are two ways to check
            // 1. get the zip file path and paste in on the website of tracing trace.playwright.dev .
            // 2. with cli command

            // close page and browser
            page.close();
            browser.close();
        }




    }
}
