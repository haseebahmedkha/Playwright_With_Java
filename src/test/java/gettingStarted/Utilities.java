package gettingStarted;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;


public class Utilities {

    // A Method which Recieve any Locator and Take a ScreenShot
    public static String takeScreenShotOfLocator(Page page,String locator, String nameofScreenShot){
        page.locator(locator).screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(nameofScreenShot + ".png")));
        return locator;
    }

    // A Method Takes a Full Screenshot and Saved in a File
    public static byte[] captureScreenShot(Page page){
        SimpleDateFormat formatter = new SimpleDateFormat("dd_MM_yy_HH_ss");
        Date date = new Date();
        String newDate = formatter.format(date);
        // Remove setFullPage if you want only ScreenShot of a Web Page
        byte[] arr = page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Paths.get("ScreenShots/" + newDate + ".png")));
        return arr;
    }
}
