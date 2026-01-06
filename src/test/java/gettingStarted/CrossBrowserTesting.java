package gettingStarted;

// Importing Playwright core classes
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

// Importing TestNG annotations
import org.testng.annotations.*;

public class CrossBrowserTesting {

    // Browser instance (Chromium / Firefox / WebKit)
    Browser browser;

    // Page instance to interact with web elements
    Page page;

    // Playwright main engine
    Playwright playwright;

    /**
     * Setup method
     * -------------------------
     * This method runs before every test.
     * It initializes Playwright and launches the browser
     * based on the parameter passed from TestNG XML.
     *
     * @param browserName - Browser name (Chrome, Firefox, Safari)
     */
    @Parameters("browserName")
    @BeforeMethod
    public void setup(@Optional("chrome") String browserName){

        // Create Playwright instance
        playwright = Playwright.create();

        // BrowserType reference for dynamic browser selection
        BrowserType browserType = null;

        // Cross-browser logic using parameters
        if (browserName.equalsIgnoreCase("Chrome")){
            browserType = playwright.chromium();
        }
        else if (browserName.equalsIgnoreCase("Firefox")){
            browserType = playwright.firefox();
        }
        else if (browserName.equalsIgnoreCase("Safari")) {
            browserType = playwright.webkit();
        }

        // Launch browser with UI (headless = false) and slow motion for learning visibility
        browser = browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000)
        );

        // Open a new browser page
        page = browser.newPage();
    }

    /**
     * Test Case: Login Page Title Verification
     * -----------------------------------------
     * This test navigates to the login page
     * and prints the page title.
     */
    @Test
    public void loginTest() throws InterruptedException{

        // Navigate to application URL
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        // Temporary static wait (used here only for learning/demo purposes)
        Thread.sleep(3000);

        // Print page title to console
        System.out.println("The Title of the Page is: " + page.title());
    }

    /**
     * Tear Down Method
     * -------------------------
     * This method runs after each test execution.
     * It closes the page, browser, and Playwright instance
     * to avoid memory leaks.
     */
    @AfterMethod
    public void tearDown(){

        // Close page
        page.close();

        // Close browser
        browser.close();

        // Close Playwright engine
        playwright.close();
    }
}
