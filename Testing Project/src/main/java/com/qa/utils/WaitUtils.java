package com.qa.utils;
import org.openqa.selenium.*; import org.openqa.selenium.support.ui.*; import java.time.Duration; import com.qa.config.ConfigReader;
public class WaitUtils { private final WebDriverWait w;
  public WaitUtils(WebDriver d){ w=new WebDriverWait(d, Duration.ofSeconds(Long.parseLong(ConfigReader.get("timeout")))); }
  public WebElement visible(WebElement e){ return w.until(ExpectedConditions.visibilityOf(e)); }
  public WebElement clickable(WebElement e){ return w.until(ExpectedConditions.elementToBeClickable(e)); }
  public boolean urlContains(String s){ return w.until(ExpectedConditions.urlContains(s)); }
}
