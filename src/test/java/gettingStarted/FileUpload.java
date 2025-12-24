package gettingStarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.nio.file.Path;
import java.util.Scanner;

public class FileUpload {

    public static void main(String[] args) {
        // Initiate Browser
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(200));
        Page page = browser.newPage();
        // code for upload a single file
        page.navigate("https://the-internet.herokuapp.com/upload");
        page.locator("xpath=").setInputFiles(Path.of(System.getProperty("user.dir")+ "/files/nameoffile.png"));

        // code for upload Multiple File
        // Store all the file in an array
        Path[] files = {
                Path.of(System.getProperty("user.dir")+ "/files/nameoffile.png"),
        };
        page.locator("").setInputFiles(files);

    }
}
