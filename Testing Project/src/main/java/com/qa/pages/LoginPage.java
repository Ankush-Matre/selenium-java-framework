package com.qa.pages;
import org.openqa.selenium.WebElement; import org.openqa.selenium.support.FindBy;
public class LoginPage extends BasePage {
  @FindBy(id="username") private WebElement username;
  @FindBy(id="password") private WebElement password;
  @FindBy(css="button[type='submit']") private WebElement loginBtn;
  @FindBy(id="flash") private WebElement flash;
  public LoginPage login(String u,String p){ type(username,u); type(password,p); click(loginBtn); return this; }
  public String flashMessage(){ return text(flash); }
}
