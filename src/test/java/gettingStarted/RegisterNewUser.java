package gettingStarted;

import com.github.javafaker.Faker;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class RegisterNewUser {

    public static void main(String[] args){

        /**
         * Step 1: Launch Chromium Browser
         * - headless(false) → opens browser visibly
         * - slowMo(3000) → slows down actions by 3 seconds for easier observation
         */
        Browser browser = Playwright.create()
                .chromium()
                .launch(new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(3000));

        /**
         * Step 2: Open a new page and navigate to the login page
         */
        Page page = browser.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        /**
         * Step 3: Click "New user? Signup" to go to registration page
         */
        page.getByText("New user? Signup").click();

        /**
         * Step 4: Verify the Submit button is initially disabled
         */
        PlaywrightAssertions.assertThat(page.locator("xpath=//button[@type='submit']")).isDisabled();

        /**
         * Step 5: Generate fake user data using JavaFaker
         */
        Faker faker = new Faker();
        String firstname = faker.name().firstName();
        String lastname = faker.name().lastName();
        String gmail = "@gmail.com";

        /**
         * Step 6: Fill SignUp form
         */
        page.getByPlaceholder("Name").fill(faker.name().fullName()); // full name
        page.getByPlaceholder("Email").fill(firstname + "_" + lastname + gmail); // random email
        page.getByPlaceholder("Password").fill("haseebahmed"); // password

        /**
         * Step 7: Debugging point
         * - Pause allows you to manually inspect the browser state
         */
        page.pause();

        /**
         * Step 8: Handle Checkboxes
         */
        page.locator("xpath=//input[@id='6901f340baf22d255dee691f']").click(); // click checkbox
        PlaywrightAssertions.assertThat(page.locator("xpath=//input[@id='6901f340baf22d255dee691f']")).isChecked(); // verify

        /**
         * Step 9: Handle Radio Buttons
         */
        page.locator("xpath=//input[@id='gender2']").click(); // select "gender2"
        PlaywrightAssertions.assertThat(page.locator("xpath=//input[@id='gender2']")).isChecked(); // verify selection

        /**
         * Step 10: Handle Single Select Dropdown
         */
        page.locator("#state").selectOption("Kerala");

        /**
         * Step 11: Handle Multi-Select Dropdown
         */
        String[] values = {"Playing","Swimming","Singing"};
        page.locator("#hobbies").selectOption(values);

        /**
         * Step 12: Verify Submit button is enabled after filling the form
         */
        PlaywrightAssertions.assertThat(page.locator("xpath=//button[@type='submit']")).isEnabled();

        /**
         * Step 13: Submit the form
         */
        page.locator("xpath=//button[@type='submit']").click();

        /**
         * Step 14: Wait for some time to observe results (optional)
         */
        page.waitForTimeout(5000);

        /**
         * Step 15: Close browser and page
         */
        page.close();
        browser.close();
    }
}
