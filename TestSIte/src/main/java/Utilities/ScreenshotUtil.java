package Utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static void Screenshot(WebDriver driver, String screenshotName) {

        String timeStamp =
                new SimpleDateFormat("ddMMyyyy_HHmmss")
                        .format(new Date());

        String fileName =
                screenshotName + "_" + timeStamp + ".png";

        String path =
                System.getProperty("user.dir")
                        + "/Screenshots/"
                        + fileName;

        try {

            File src =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.FILE);

            File dest = new File(path);

            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot Saved Successfully");

        } catch (IOException e) {

            System.out.println("Screenshot Failed");

            e.printStackTrace();
        }
    }
}