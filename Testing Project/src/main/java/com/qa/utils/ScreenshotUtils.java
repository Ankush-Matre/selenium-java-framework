package com.qa.utils;
import org.openqa.selenium.*; import org.apache.commons.io.FileUtils; import java.io.File; import java.time.LocalDateTime; import java.time.format.DateTimeFormatter;
public class ScreenshotUtils {
  public static String capture(WebDriver d,String name){
    try{ File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
      String path="test-output/screenshots/"+name+"_"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))+".png";
      FileUtils.copyFile(src,new File(path)); return path; }catch(Exception e){ return ""; }
  }
}
