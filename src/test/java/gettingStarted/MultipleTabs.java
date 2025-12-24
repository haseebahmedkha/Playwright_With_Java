package gettingStarted;

import com.microsoft.playwright.*;

public class MultipleTabs {

    public static void main(String[] args){

        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        // for Multiple tabls
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        // use this call back method to go to next tab
        Page newpage = context.waitForPage(()-> {
            page.locator("//div[@class='container-child']//a[4]//*[name()='svg']//*[name()='path' and contains(@d,'M353.701,0')]").click();
        });

        newpage.getByText("email").last().fill("Haseebahmed");
        // Buildin Debugging Method
        newpage.pause();
        // for changing tabs
        page.bringToFront();
        newpage.bringToFront();
        page.bringToFront();

        // for closing tabs
        newpage.close();
        page.close();
        context.close();
        browser.close();




    }
}
