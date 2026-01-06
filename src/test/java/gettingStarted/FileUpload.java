package gettingStarted;

// Importing Playwright browser-related classes
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

// Importing Path class to handle file paths
import java.nio.file.Path;
import java.util.Scanner;

public class FileUpload {

    public static void main(String[] args) {

        /**
         * Step 1: Launch Browser
         * -----------------------
         * - Launching Chromium browser
         * - headless = false → browser visible for learning/demo
         * - slowMo = 200 → slows actions to observe execution
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(200));

        // Create a new page
        Page page = browser.newPage();

        /**
         * Step 2: Navigate to File Upload page
         */
        page.navigate("https://the-internet.herokuapp.com/upload");

        /**
         * ===========================
         * Single File Upload
         * ===========================
         * - setInputFiles() is used to upload files
         * - File path is dynamically fetched using project directory
         */
        page.locator("xpath=")
                .setInputFiles(
                        Path.of(System.getProperty("user.dir") + "/files/nameoffile.png")
                );

        /**
         * ===========================
         * Multiple File Upload
         * ===========================
         * - Store file paths in a Path array
         * - Useful when uploading multiple files at once
         */
        Path[] files = {
                Path.of(System.getProperty("user.dir") + "/files/nameoffile.png"),
        };

        // Upload multiple files using Path array
        page.locator("").setInputFiles(files);

    }
}
