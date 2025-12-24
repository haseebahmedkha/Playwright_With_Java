package gettingStarted;

import com.microsoft.playwright.*;

public class Slider {
    public static void main(String[] args){

        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(100));
        Page page = browser.newPage();
        // Navigate to the site
        page.navigate("https://jqueryui.com/slider/");

        FrameLocator frameLocator = page.frameLocator(".demo-frame");
        Locator locator = frameLocator.locator("//span[@class='ui-slider-handle ui-corner-all ui-state-default']");
        locator.focus();
        for(int i=0; i<=10; i++){
            page.keyboard().press("ArrowRight");

        }

        page.close();
        browser.close();

    }
}
