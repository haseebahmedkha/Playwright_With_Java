package gettingStarted;

// Importing Playwright core classes
import com.microsoft.playwright.*;

// Importing Path utilities for file handling
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUploadWithoutInputTag {

    public static void main(String[] args){

        /**
         * Step 1: Launch Browser
         * ---------------------
         * - Chromium browser is launched
         * - headless = false → visible browser for learning/demo
         * - slowMo = 200 → slows down execution for observation
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(200));

        // Create a new browser page
        Page page = browser.newPage();

        /**
         * Step 2: Navigate to File Upload Page
         */
        page.navigate("https://the-internet.herokuapp.com/upload");

        /**
         * Step 3: Handle File Upload WITHOUT input tag
         * --------------------------------------------
         * - Some applications hide the <input type="file">
         * - Playwright provides FileChooser to handle such cases
         * - waitForFileChooser waits for the OS file picker event
         */
        FileChooser fileChooser =
                page.waitForFileChooser(() ->
                        page.locator("#drag-drop-upload").click()
                );

        /**
         * ===========================
         * Single File Upload
         * ===========================
         * - Upload a single file using absolute path
         */
        fileChooser.setFiles(
                Paths.get("paste the path file with filename")
        );

        /**
         * ===========================
         * Multiple File Upload
         * ===========================
         * - Store multiple file paths in a Path array
         * - Useful for applications allowing bulk uploads
         */
        Path[] files = {
                Paths.get(""),
                Paths.get("")
        };

        // Upload multiple files
        fileChooser.setFiles(files);

        /**
         * Step 4: Close browser resources
         */
        page.close();
        browser.close();

    }
}
