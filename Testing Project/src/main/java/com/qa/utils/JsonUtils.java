package com.qa.utils;
import com.fasterxml.jackson.databind.*; import java.io.File;
public class JsonUtils { public static <T> T read(String path,Class<T> cls){ try{ return new ObjectMapper().readValue(new File(path),cls);}catch(Exception e){ throw new RuntimeException(e);} } }
