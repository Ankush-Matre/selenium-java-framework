package com.qa.utils;
import com.aventstack.extentreports.*; import org.testng.*; import static com.qa.base.DriverFactory.get;
public class TestListener implements ITestListener {
  private static final ThreadLocal<ExtentTest> T=new ThreadLocal<>();
  public void onTestStart(ITestResult r){ T.set(ExtentManager.get().createTest(r.getMethod().getMethodName())); }
  public void onTestSuccess(ITestResult r){ T.get().pass("PASSED"); }
  public void onTestFailure(ITestResult r){ String shot=ScreenshotUtils.capture(get(),r.getName()); T.get().fail(r.getThrowable()); if(!shot.isEmpty()) T.get().addScreenCaptureFromPath(shot); }
  public void onFinish(ITestContext c){ ExtentManager.get().flush(); }
}
