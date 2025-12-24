package gettingStarted;

import com.microsoft.playwright.*;

public class DragAndDrop {

    public static void main(String[] args) {

        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000));
        Page page = browser.newPage();
        // Navigate to the site
        page.navigate("https://jqueryui.com/droppable/");

        FrameLocator frameLocator = page.frameLocator(".demo-frame");

        // 1. 1st Method
        //frameLocator.locator("//p[normalize-space()='Drag me to my target']").dragTo(frameLocator.locator("//div[@id='droppable']"));

        // 2. 2nd Method
        frameLocator.locator("//p[normalize-space()='Drag me to my target']").hover();
        page.mouse().down();
        frameLocator.locator("//div[@id='droppable']").hover();
        page.mouse().up();

        // close
        page.close();
        browser.close();
    }
}
