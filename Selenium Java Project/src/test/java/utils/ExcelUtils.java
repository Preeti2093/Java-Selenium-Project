package utils;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	static String projectPath; 
	static XSSFWorkbook wb; 
	static XSSFSheet xs; 
	
	public static void main(String[] args) throws IOException {
		getRowCount();
		getColCount();
		getCellDataString(1,2); 
		getCellDataNumber(1,1); 
	}
	
	public ExcelUtils(String excelPath, String sheetname) throws IOException
	{
		
	 projectPath = System.getProperty("user.dir"); 
	//XSSFWorkbook wb = new XSSFWorkbook(projectPath+); 
	 wb = new XSSFWorkbook(excelPath);
	 xs = wb.getSheet(sheetname);
		
	}
	public static int getRowCount() throws IOException
	{
		 
		int rowCount = xs.getPhysicalNumberOfRows(); 
		//System.out.println("No of row count " +rowCount);
		return rowCount;
	}
	
	public static int getColCount() throws IOException
	{
		 
		int colCount = xs.getRow(0).getPhysicalNumberOfCells(); 
		//System.out.println("No of column count " +colCount);
		return colCount;
	}
	
	public static String getCellDataString(int rowNum, int colNum) throws IOException
	{
		String data = xs.getRow(rowNum).getCell(colNum).getStringCellValue(); 
		//System.out.println("The data is "+data);
		return data;
	}

	
	
	public static double getCellDataNumber(int rowNum, int colNum) throws IOException
	{
		double data = xs.getRow(rowNum).getCell(colNum).getNumericCellValue(); 
		//System.out.println("The data is "+data);
		return data;
	}

}
