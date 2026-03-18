
package com.selenium.automation.UseCase2.utilities;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.selenium.automation.UseCase2.base.BaseTest;

public class TakeScreenshot extends BaseTest {

    public static String captureScreenshot() throws IOException {
        // Timestamp    	
    	Date date = new Date();
        String screenshotName = date.toString().replace(" ", "_") + ".jpg";
        // Directory
        String screenshotDir =
                System.getProperty("user.dir") + "/test-output/Screenshots/";
        // ScreenShot Path.
        String screenshotPath = screenshotDir + screenshotName;
        // Capture
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File(screenshotPath));
        
        return screenshotPath;
    }
}

