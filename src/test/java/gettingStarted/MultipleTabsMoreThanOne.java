package gettingStarted;

import com.microsoft.playwright.*;

import java.util.List;

public class MultipleTabsMoreThanOne {
    public static void main(String[] args){

        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        Locator allLinks = page.locator("//div[@class='social']//a");

        // for clicking and open the tabs
        for (int i=0; i<allLinks.count(); i++){
            allLinks.nth(i).click();
        }

        List<Page> allPages = context.pages();

        for (Page p : allPages){
            String title = p.title();
            if (title.contains("Facebook")){
                p.bringToFront();
                p.getByText("email").last().clear();
                p.getByText("email").last().fill("haseebahmed@gmail.com");
                break;

            }


        }

        page.bringToFront();
        page.getByPlaceholder("Enter Email").fill("hassi@gmail.com");


        context.close();
        browser.close();


    }
}
