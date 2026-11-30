package com.qa.tests;
import com.qa.base.BaseTest; import com.qa.pages.*; import org.testng.Assert; import org.testng.annotations.Test;
public class DashboardTests extends BaseTest {
  @Test public void secureAreaHeading(){ new LoginPage().login("tomsmith","SuperSecretPassword!"); Assert.assertTrue(new DashboardPage().heading().contains("Secure Area")); }
}
