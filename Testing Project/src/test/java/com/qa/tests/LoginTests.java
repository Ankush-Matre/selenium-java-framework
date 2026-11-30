package com.qa.tests;
import com.qa.base.BaseTest; import com.qa.pages.*; import com.qa.utils.RetryAnalyzer; import org.testng.Assert; import org.testng.annotations.*;
public class LoginTests extends BaseTest {
  @Test(retryAnalyzer=RetryAnalyzer.class, description="Valid login navigates to secure area")
  public void validLogin(){ String msg=new LoginPage().login("tomsmith","SuperSecretPassword!").flashMessage(); Assert.assertTrue(msg.contains("You logged into a secure area")); }
  @Test(dataProvider="invalid") public void invalidLogin(String u,String p){ String msg=new LoginPage().login(u,p).flashMessage(); Assert.assertTrue(msg.contains("invalid")); }
  @DataProvider(name="invalid") public Object[][] data(){ return new Object[][]{{"wrong","wrong"},{"tomsmith","wrong"}}; }
}
