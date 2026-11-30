package com.qa.base;
import com.qa.config.ConfigReader; 
import org.testng.annotations.*;
public class BaseTest {
  
  @BeforeMethod(alwaysRun=true) @Parameters({"browser"})
  public void setUp(@Optional String browser){
    String b = browser!=null?browser:ConfigReader.get("browser");
    boolean headless = Boolean.parseBoolean(System.getProperty("headless", ConfigReader.get("headless")));
    DriverFactory.init(b, headless);
    DriverFactory.get().get(ConfigReader.get("baseUrl"));
  }
  @AfterMethod(alwaysRun=true) public void tearDown(){ DriverFactory.quit(); }
}
