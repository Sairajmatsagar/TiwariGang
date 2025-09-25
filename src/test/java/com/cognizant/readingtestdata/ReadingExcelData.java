package com.cognizant.readingtestdata;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelData {
	public static void main(String[] args) throws IOException {
		
		 FileInputStream fis = new FileInputStream("C:\\Users\\2429513\\OneDrive - Cognizant\\Desktop\\TestData.xlsx");
	     Workbook workbook= WorkbookFactory.create(fis);
	      org.apache.poi.ss.usermodel.Sheet testdata= workbook.getSheet("testdata");
	    //  String username=testdata.getRow(1).getCell(0).getStringCellValue();
	    //   System.out.println(username);
	       
	       for(int i=0;i<testdata.getPhysicalNumberOfRows();i++) {
	    	   for(int j=0;j<testdata.getRow(i).getLastCellNum();j++) {
	    		   System.out.print(testdata.getRow(i).getCell(j).toString()+"   ");
	    	   }
	    	   System.out.println();
	       }
	}
	

}
