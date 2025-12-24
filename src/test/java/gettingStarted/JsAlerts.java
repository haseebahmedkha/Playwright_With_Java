package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;

public class JsAlerts {

    public static void main(String[] args){

        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        Page page = browser.newPage();
        page.navigate("https://the-internet.herokuapp.com/javascript_alerts");

//        // for Alert Box
//        page.onDialog(dialog -> {
//            String actualResult = dialog.message();
//            Assert.assertTrue(actualResult.contains("I am a JS Alert"));
//            dialog.accept();
//        });
//        page.locator("xpath=//button[@onclick='jsAlert()']").click();


//        // for Alert Confirm
//        page.onDialog(dialog -> {
//            String actualResult = dialog.message();
//            Assert.assertTrue(actualResult.contains("I am a JS Confirm"));
//            // for ok
//            dialog.accept();
//            // for cancel
//            //dialog.dismiss();
//        });
//        page.locator("xpath=//button[@onclick='jsConfirm()']").click();

        // for Alert Prompt
        page.onDialog(dialog -> {
            String actualResult = dialog.message();
            Assert.assertTrue(actualResult.contains("I am a JS prompt"));
            // for ok
            dialog.accept("haseeb ahmed");
            // for cancel
            //dialog.dismiss();
        });
        page.locator("//button[@onclick='jsPrompt()']").click();

        // For Closing Browser
        page.close();
        browser.close();



    }
}
