package com.qa.utils;
import org.testng.*;
public class RetryAnalyzer implements IRetryAnalyzer { private int count=0; private static final int MAX=2;
  public boolean retry(ITestResult r){ if(count<MAX){ count++; return true; } return false; }
}
