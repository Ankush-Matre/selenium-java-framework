package com.qa.pages;
import com.qa.utils.WaitUtils; import org.openqa.selenium.*; import org.openqa.selenium.support.PageFactory; import static com.qa.base.DriverFactory.get;
public class BasePage { protected WebDriver driver; protected WaitUtils wait;
  public BasePage(){ this.driver=get(); PageFactory.initElements(driver,this); this.wait=new WaitUtils(driver); }
  protected void click(WebElement e){ wait.visible(e); e.click(); }
  protected void type(WebElement e,String t){ wait.visible(e); e.clear(); e.sendKeys(t); }
  protected String text(WebElement e){ wait.visible(e); return e.getText(); }
  protected boolean isDisplayed(WebElement e){ try{ return wait.visible(e).isDisplayed(); }catch(Exception ex){ return false; } }
}
