package com.qa.utils;
import org.apache.poi.ss.usermodel.*; import org.apache.poi.xssf.usermodel.XSSFWorkbook; import java.io.*;
public class ExcelUtils {
  public static Object[][] read(String file,String sheet){
    try(Workbook wb=new XSSFWorkbook(new FileInputStream(file))){ Sheet s=wb.getSheet(sheet); int rows=s.getPhysicalNumberOfRows(), cols=s.getRow(0).getPhysicalNumberOfCells(); Object[][] data=new Object[rows-1][cols];
      for(int i=1;i<rows;i++){ for(int j=0;j<cols;j++){ Cell c=s.getRow(i).getCell(j); data[i-1][j]=c==null?"":c.toString(); } } return data; }catch(Exception e){ throw new RuntimeException(e); }
  }
}
