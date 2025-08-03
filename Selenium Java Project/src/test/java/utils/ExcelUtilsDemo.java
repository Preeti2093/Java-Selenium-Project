package utils;

import java.io.IOException;

public class ExcelUtilsDemo {
	public static void main(String[] args) throws IOException {
		
		String projectPath = System.getProperty("user.dir"); 
		String excelPath = projectPath+"/excel/TestData1.xlsx"; 
		ExcelUtils excel = new ExcelUtils(excelPath, "Sheet1"); 
		excel.getColCount();
		excel.getRowCount();
		excel.getCellDataString(0, 0);
		excel.getCellDataNumber(1, 1);
	}

}
