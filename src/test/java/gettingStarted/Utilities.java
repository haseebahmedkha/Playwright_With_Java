package gettingStarted;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Utilities {

    /**
     * Method: takeScreenShotOfLocator
     * ---------------------------------
     * Captures a screenshot of a specific element on the page.
     *
     * @param page - the Playwright Page object
     * @param locator - the element locator (CSS, XPath, or Playwright selector)
     * @param nameofScreenShot - the filename for the screenshot (without extension)
     * @return locator - returns the locator for reference (optional)
     *
     * Usage:
     * Utilities.takeScreenShotOfLocator(page, "xpath=//button[@id='login']", "LoginButtonScreenshot");
     */
    public static String takeScreenShotOfLocator(Page page, String locator, String nameofScreenShot){
        page.locator(locator)
                .screenshot(new Locator.ScreenshotOptions()
                        .setPath(Paths.get(nameofScreenShot + ".png")));
        return locator;
    }

    /**
     * Method: captureScreenShot
     * -------------------------
     * Captures a full-page screenshot of the current page.
     * Saves the screenshot in the "ScreenShots" folder with a timestamp in the filename.
     *
     * @param page - the Playwright Page object
     * @return byte[] - returns the screenshot as a byte array (optional, can be used for reporting)
     *
     * Usage:
     * Utilities.captureScreenShot(page);
     */
    public static byte[] captureScreenShot(Page page){
        // Generate timestamp for unique file name
        SimpleDateFormat formatter = new SimpleDateFormat("dd_MM_yy_HH_mm_ss");
        Date date = new Date();
        String newDate = formatter.format(date);

        // Capture full page screenshot and save it
        byte[] arr = page.screenshot(new Page.ScreenshotOptions()
                .setFullPage(true) // captures the entire page, not just visible viewport
                .setPath(Paths.get("ScreenShots/" + newDate + ".png")));

        return arr;
    }
}
