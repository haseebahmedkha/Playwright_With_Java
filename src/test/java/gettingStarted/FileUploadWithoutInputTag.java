package gettingStarted;

import com.microsoft.playwright.*;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUploadWithoutInputTag {

    public static void main(String[] args){

        // Initiate Browser
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(200));
        Page page = browser.newPage();
        // code for upload a single file
        page.navigate("https://the-internet.herokuapp.com/upload");
        // page.locator("#drag-drop-upload").click();
        FileChooser fileChooser = page.waitForFileChooser(()-> page.locator("#drag-drop-upload").click());
        // getting and uploading single file
        fileChooser.setFiles(Paths.get("paste the path file with filename"));

        // for multiple, we use path Array
        Path[] files = {
          Paths.get(""),
          Paths.get("")
        };
        fileChooser.setFiles(files);

        page.close();
        browser.close();



    }
}
