package gettingStarted;

import com.microsoft.playwright.*;

import java.util.List;
import java.util.regex.Pattern;

public class Iframes {
    public static void main(String[] args){

        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        Page page = browser.newPage();
        page.navigate("https://www.redbus.in/");

        page.locator("//button[@aria-label='Account']").click();
        page.locator("//button[@aria-label='Log in']").click();

        // Checking How many Iframes we have
        List<Frame> allFrames = page.frames();
        System.out.println("Total # of iFrames: " + allFrames);

        // Method 1 for Iframes by frameLocator
        page.frameLocator("//div[@aria-label='Login to get exciting offers']").locator("//input[@type='text']").fill("haseeb ahmed");

        // Method 2 for Iframes byframebyUrl
        Frame frame = page.frameByUrl(Pattern.compile(".*login.*"));
        frame.locator("").fill("haseeeb");

        page.close();
        browser.close();

    }
}
