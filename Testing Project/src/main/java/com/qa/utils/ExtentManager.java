package com.qa.utils;
import com.aventstack.extentreports.*; import com.aventstack.extentreports.reporter.ExtentSparkReporter;
public class ExtentManager { private static ExtentReports e;
  public static synchronized ExtentReports get(){ if(e==null){ ExtentSparkReporter r=new ExtentSparkReporter("test-output/ExtentReport.html"); r.config().setDocumentTitle("Automation Report"); r.config().setReportName("Selenium Framework"); e=new ExtentReports(); e.attachReporter(r); e.setSystemInfo("Framework","Selenium 4 + TestNG"); } return e; }
}
