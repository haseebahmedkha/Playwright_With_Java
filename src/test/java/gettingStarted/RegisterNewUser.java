package gettingStarted;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class RegisterNewUser {

    public static void main(String[] args){


        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(3000));
        Page page = browser.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        page.getByText("New user? Signup").click();
        PlaywrightAssertions.assertThat(page.locator("xpath=//button[@type='submit']")).isDisabled();

        // for Genarate Fake Data
        Faker faker = new Faker();
        String firstname = faker.name().firstName();
        String lastname = faker.name().lastName();
        String gmail = "@gmail.com";

        // SignUp Page
        page.getByPlaceholder("Name").fill(faker.name().fullName());
        // generate Random email on Every Test
        page.getByPlaceholder("Email").fill(firstname + "_" + lastname + gmail);
        page.getByPlaceholder("Password").fill("haseebahmed");

        // For Debugging, we can use Pause method to check
        page.pause();

        // checkbox
        page.locator("xpath=//input[@id='6901f340baf22d255dee691f']").click();
        // you can also check by name
        // page.getByText("AWS").click();
        PlaywrightAssertions.assertThat(page.locator("xpath=//input[@id='6901f340baf22d255dee691f']")).isChecked();

        // Radio Button
        page.locator("xpath=//input[@id='gender2']").click();
        PlaywrightAssertions.assertThat(page.locator("xpath=//input[@id='gender2']")).isChecked();

        // single select dropdown
        page.locator("#state").selectOption("Kerala");

        // Multiple selected dropdown
        // Created an Array to Store Multiple Data
        String[] values = {"Playing","Swimming","Singing"};
        page.locator("#hobbies").selectOption(values);

        PlaywrightAssertions.assertThat(page.locator("xpath=//button[@type='submit']")).isEnabled();
        page.locator("xpath=//button[@type='submit']").click();

        page.waitForTimeout(5000);

        browser.close();
        page.close();





    }
}
