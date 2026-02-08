package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadExcelData {
	
	public static String getDataValue(int rowValue, int columnValue) {
		String data=null;
		
		try {
			
			File file=new File("C:\\Users\\NC\\OneDrive\\Documents\\Book1.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet=book.getSheet("Sheet1");
			Row row=sheet.getRow(2);
			Cell cell=row.getCell(0);
			/*
			 * String data=cell.getStringCellValue(); 
			 * System.out.println(data);
			 */
			DataFormatter dataFormat=new DataFormatter();
			data=dataFormat.formatCellValue(cell);
			/* System.out.println(data); */
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
		
	}
	
	
	public static void getAllData() {
		try {
			File file = new File("C:\\DataDriven\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			
			int lastRowCount = sheet.getLastRowNum();
			System.out.println("No of Rows: "+lastRowCount);
			
			short lastCellCount = sheet.getRow(0).getLastCellNum();
			System.out.println("No of Columns: "+lastCellCount);
			
			for (int i = 0; i < lastRowCount; i++) {
				Row row = sheet.getRow(i);
				for (int j = 0; j < lastCellCount; j++) {
					Cell cell = row.getCell(j);
					//Formatting
					DataFormatter dataFormat = new DataFormatter();
					String data = dataFormat.formatCellValue(cell);
					System.out.println(data);
				} 
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	
	public static void writeData() {
		try {
			File file = new File("C:\\Users\\NC\\OneDrive\\Documents\\Book1.xlsx");
			FileInputStream fileInput=new FileInputStream(file);
			Workbook book = new XSSFWorkbook(fileInput);
			book.createSheet("IPT_FEB_003").createRow(0).createCell(0).setCellValue("thiyo");
			FileOutputStream fileOut=new FileOutputStream(file);
			book.write(fileOut);
			System.out.println("--------successfully created------");
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
      public static void main(String[] args) {
    	  getDataValue(4,3);
	}

}
