package com.qa.pages;
import org.openqa.selenium.WebElement; import org.openqa.selenium.support.FindBy;
public class DashboardPage extends BasePage {
  @FindBy(css="h2") private WebElement heading;
  @FindBy(css="a[href='/logout']") private WebElement logout;
  public String heading(){ return text(heading); }
  public void logout(){ click(logout); }
}
