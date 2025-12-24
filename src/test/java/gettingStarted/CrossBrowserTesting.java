package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.*;

public class CrossBrowserTesting {

    Browser browser;
    Page page;
    Playwright playwright;

    @Parameters("browserName")
    @BeforeMethod
    public void setup(@Optional("chrome") String browserName){
        playwright = Playwright.create();
        BrowserType browserType = null;

        if (browserName.equalsIgnoreCase("Chrome")){
            browserType = playwright.chromium();
        }
        else if (browserName.equalsIgnoreCase("Firefox")){
            browserType = playwright.firefox();
        } else if (browserName.equalsIgnoreCase("Safari")) {
            browserType = playwright.webkit();
            
        }

        browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        page = browser.newPage();

    }

    @Test
    public void loginTest() throws InterruptedException{
        page.navigate("https://freelance-learn-automation.vercel.app/login");
        Thread.sleep(3000);
        System.out.println("The Title of the Page is: " + page.title());

    }

    @AfterMethod
    public void tearDown(){
        page.close();
        browser.close();
        playwright.close();
    }
}
