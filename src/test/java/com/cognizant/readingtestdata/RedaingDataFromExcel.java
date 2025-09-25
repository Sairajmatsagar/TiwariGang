package com.cognizant.readingtestdata;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class RedaingDataFromExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\2429513\\OneDrive - Cognizant"
				+ "\\Desktop\\TestData.xlsx");    
		Workbook testdata=WorkbookFactory.create(fis);
		Sheet testdatasheet = testdata.getSheet("testdata");
		
	int rowcount=testdatasheet.getPhysicalNumberOfRows();
//		System.out.println(rowcount);
//		String username=testdatasheet.getRow(2).getCell(0).toString();
//		System.out.println(username);
//		String pass=testdatasheet.getRow(0).getCell(1).toString();
//	    System.out.println(pass);
	    
	    for(int i=0;i<rowcount;i++) {
	    	for(int j=0; j<testdatasheet.getRow(i).getPhysicalNumberOfCells();j++) {
	    		String cellvalue=testdatasheet.getRow(i).getCell(j).toString();
	    	    System.out.print(cellvalue+"     |     ");
	    	}
	    	System.out.println();
	    }
	    }

}
