package org.example.utility;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenShotUtil {
    public static void takeScreenShot(WebDriver driver, String name) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        try {
            File src = ts.getScreenshotAs(OutputType.FILE);
            String path = ConfigReader.getProperty("screenshotPath");
            File dest = new File(System.getProperty("user.dir") + "/" + path + "/" + name + ".png");
            dest.getParentFile().mkdirs();
            FileUtils.copyFile(src, dest);
            System.out.println(name + ": Screenshot has been captured at " + dest.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
