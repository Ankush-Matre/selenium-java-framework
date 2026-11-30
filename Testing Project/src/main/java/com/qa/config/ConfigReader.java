package com.qa.config;
import java.io.*; import java.util.Properties;
public class ConfigReader {
  private static final Properties P=new Properties();
  static{ try(InputStream in=ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")){ P.load(in);}catch(Exception e){ throw new RuntimeException(e);} }
  public static String get(String k){ return System.getProperty(k, P.getProperty(k)); }
}
