package gettingStarted;

// Importing all Playwright core classes
import com.microsoft.playwright.*;

public class DragAndDrop {

    public static void main(String[] args) {

        /**
         * Step 1: Launch Browser
         * -------------------------
         * - Launching Chromium browser
         * - headless = false → visible browser for learning/demo
         * - slowMo = 2000 → slows actions for better observation
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(2000));

        // Create a new browser page
        Page page = browser.newPage();

        /**
         * Step 2: Navigate to Drag and Drop demo site
         */
        page.navigate("https://jqueryui.com/droppable/");

        /**
         * Step 3: Switch to iframe
         * -------------------------
         * Drag and Drop elements are inside an iframe (.demo-frame),
         * so FrameLocator is required to interact with elements inside it.
         */
        FrameLocator frameLocator = page.frameLocator(".demo-frame");

        /**
         * ===========================
         * Drag and Drop Methods
         * ===========================
         */

        // 🔹 Method 1: Built-in dragAndDrop (commented for learning purpose)
        // Uses Playwright's direct dragTo API
        /*
        frameLocator
                .locator("//p[normalize-space()='Drag me to my target']")
                .dragTo(frameLocator.locator("//div[@id='droppable']"));
        */

        // 🔹 Method 2: Mouse Actions (Manual Drag and Drop)
        // Step-by-step mouse interaction for better control

        // Hover over draggable element
        frameLocator.locator("//p[normalize-space()='Drag me to my target']").hover();

        // Mouse button down (start drag)
        page.mouse().down();

        // Hover over drop target
        frameLocator.locator("//div[@id='droppable']").hover();

        // Mouse button up (drop element)
        page.mouse().up();

        /**
         * Step 4: Close browser resources
         */
        page.close();
        browser.close();
    }
}
