package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Getalldata {
	public static void getAllData() {
	try {
		File file = new File("C:\\Users\\srila\\Downloads\\DataDriven_IPT.xlsx");

		Workbook book = new XSSFWorkbook(file);
		Sheet sheet = book.getSheet("Sheet1");
	
		int lastRowno = sheet.getLastRowNum();
	    System.out.println("No of rows: "+ lastRowno);
		int lastCellno= sheet.getLastRowNum();
	    System.out.println("No of columns: "+ lastCellno);
		for (int i = 1; i <= lastRowno; i++) {
			Row row = sheet.getRow(i);
			for (int j = 0; j <= lastCellno; j++) {

				Cell cell = row.getCell(j);
				DataFormatter dataFormat = new DataFormatter();
				String data = dataFormat.formatCellValue(cell);
				System.out.println(data);
			} 
		}
	
		}
		catch(Exception e) {
			e.printStackTrace();
	
		}
	
	}
	
	public static void main(String[] args) {
		getparticulardata();
		getAllData();
}

	private static void getparticulardata() {
		// TODO Auto-generated method stub
		
	}


}
