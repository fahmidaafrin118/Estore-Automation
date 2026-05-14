package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        String folderPath = "reports/screenshots/";

        String filePath =
                folderPath + testName + ".png";

        try {

            // Create folder if not exists
            Files.createDirectories(
                    Paths.get(folderPath)
            );

            // Take screenshot
            File screenshot =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.FILE);

            // Destination file
            File destination =
                    new File(filePath);

            // Copy screenshot
            FileUtils.copyFile(
                    screenshot,
                    destination
            );

            System.out.println(
                    "Screenshot Saved: " + filePath
            );

        } catch (IOException e) {

            e.printStackTrace();
        }

        return filePath;
    }
}