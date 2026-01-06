package gettingStarted;

import com.microsoft.playwright.*;

public class Slider {
    public static void main(String[] args){

        /**
         * Step 1: Launch Chromium Browser
         * - headless(false) → browser opens visibly
         * - slowMo(100) → slows down actions by 100ms for observation
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(100));

        /**
         * Step 2: Open a new page and navigate to jQuery UI slider demo
         */
        Page page = browser.newPage();
        page.navigate("https://jqueryui.com/slider/");

        /**
         * Step 3: Access the slider inside an iframe
         */
        FrameLocator frameLocator = page.frameLocator(".demo-frame");

        /**
         * Step 4: Locate the slider handle
         */
        Locator sliderHandle = frameLocator.locator("//span[@class='ui-slider-handle ui-corner-all ui-state-default']");
        sliderHandle.focus();

        /**
         * Step 5: Move the slider using keyboard Arrow keys
         * - Simulates sliding action
         * - Here, pressing "ArrowRight" 10 times
         */
        for(int i = 0; i <= 10; i++){
            page.keyboard().press("ArrowRight");
        }

        /**
         * Step 6: Close the page and browser
         */
        page.close();
        browser.close();
    }
}
