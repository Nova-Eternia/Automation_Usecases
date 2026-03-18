package com.selenium.automation.UseCase3.utilities;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.selenium.automation.UseCase3.base.BaseTest;

public class TakeScreenshot extends BaseTest {
	
	public static String getScreenshot() throws IOException {
		Date date = new Date();
		String ScreenshotName = date.toString().replace(" ", "_") + ".jpg";
		String screenshotDir = System.getProperty("user.dir")+"/test-output/failTestScreenshot/";
		String screenshotPath = screenshotDir + ScreenshotName;
		
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File(screenshotPath));

        return screenshotPath;
	}

}
