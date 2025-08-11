package Day11;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelFiles {

	public static void main(String[] args) throws NullPointerException, IOException {

	//Apache poi library	
	//Excel is a file and it contains the workbook
	//workbook contains- mulitiple sheets
	//sheets contans the rows and rows contains the cell
	
	//Excel File-->Workbook-->Sheets-->Rows-->Cells
		
	//FileInputStream (class provided by java to)---> to Read the excel data
	//FileOutputStram (class provided by java to)--->Writing the excel data
		
	//Another classes are provided by the apache poi which deals with workbook ,sheets towords cells
		
	//XSSFWorkbook --->workbook
	//XSSFSheet ----> sheet
	//XSSFRow---->row
	//XSSFCell--->cell
		
	//1.reading the data from the excel file	
	
		FileInputStream file= new FileInputStream("C:\\Users\\2413639\\eclipse-workspace\\MySeleniumProject\\TestData\\Agile_Epics-User+Stories.xlsx");
	
    //2.get the workbook from the excel file	

		XSSFWorkbook workbook= new XSSFWorkbook(file);
		
	//3.reading the sheet from the workbook	
	
		XSSFSheet sheet =workbook.getSheet("Tasks");
    
	//4.get total number of the rows
		
		int totalRows=sheet.getLastRowNum();
		System.out.println("total number of the rows :"+totalRows);
		
	//5.this will get the total number of the cells in the row/table
		
	    int totalCells=	sheet.getRow(1).getLastCellNum();
		System.out.println("total number of the cells :"+totalCells);
		
	//6.read each data from row and cell and print in console
		
		for(int r=0;r<=totalRows;r++) {
			XSSFRow currentRow= sheet.getRow(r);
			for(int c=0;c<totalCells;c++) {
				XSSFCell Cell=currentRow.getCell(c);
				System.out.print(Cell.toString()+"\t");
			}
			System.out.println();
}
		workbook.close();
		file.close();
	}

}
