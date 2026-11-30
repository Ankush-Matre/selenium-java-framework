package com.qa.base;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver; import org.openqa.selenium.chrome.*; import org.openqa.selenium.firefox.*; import org.openqa.selenium.edge.*;
public class DriverFactory {
  private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();
  public static WebDriver init(String browser, boolean headless){
    WebDriver d;
    switch(browser.toLowerCase()){
      case "firefox": WebDriverManager.firefoxdriver().setup(); FirefoxOptions fo=new FirefoxOptions(); if(headless) fo.addArguments("--headless"); d=new FirefoxDriver(fo); break;
      case "edge": WebDriverManager.edgedriver().setup(); EdgeOptions eo=new EdgeOptions(); if(headless) eo.addArguments("--headless"); d=new EdgeDriver(eo); break;
      default: WebDriverManager.chromedriver().setup(); ChromeOptions co=new ChromeOptions(); co.addArguments("--disable-notifications","--start-maximized"); if(headless) co.addArguments("--headless=new"); d=new ChromeDriver(co);
    }
    d.manage().window().maximize(); TL.set(d); return d;
  }
  public static WebDriver get(){ return TL.get(); }
  public static void quit(){ if(TL.get()!=null){ TL.get().quit(); TL.remove(); } }
}
