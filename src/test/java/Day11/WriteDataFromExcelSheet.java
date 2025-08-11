package Day11;

import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//XSSFWorkbook --->workbook
	//XSSFSheet ----> sheet
	//XSSFRow---->row
	//XSSFCell--->cell

public class WriteDataFromExcelSheet {

	public static void main(String[] args) throws Exception{
		
		FileOutputStream file=new FileOutputStream("C:\\Users\\2413639\\eclipse-workspace\\MySeleniumProject\\TestData\\myFile.xlsx");
        
	  XSSFWorkbook workbook= new XSSFWorkbook();
	  
	  XSSFSheet sheet=workbook.createSheet("Data");
	  
	XSSFRow row=sheet.createRow(0);
	row.createCell(0).setCellValue("welcome");
	row.createCell(1).setCellValue("sunny");
	row.createCell(2).setCellValue("kusekar");
	row.createCell(3).setCellValue("hahah");
		
	XSSFRow row1=sheet.createRow(1);
	row1.createCell(0).setCellValue("vv ");
	row1.createCell(1).setCellValue("suncefgtrbny");
	row1.createCell(2).setCellValue("bgb");
	row1.createCell(3).setCellValue("bg");
		
	XSSFRow row2=sheet.createRow(2);
	row2.createCell(0).setCellValue("b bb");
	row2.createCell(1).setCellValue(" gb");
	row2.createCell(2).setCellValue("bgb");
	row2.createCell(3).setCellValue("bg");
	
//	XSSFSheet sheets= workbook.createSheet("sunny");
//	XSSFRow r1=sheets.createRow(0);
//	r1.createCell(0).setCellValue("sunny");
//	r1.createCell(1).setCellValue("kusekar");
//	XSSFRow r2=sheets.createRow(1);
//	r2.createCell(0).setCellValue("my name is sunny");
//	
//
//	
	

	workbook.write(file);
	
	int totalrows=sheet.getLastRowNum();
	int totalCells=sheet.getRow(0).getLastCellNum();
	
	for(int r=0;r<=totalrows;r++) {
		XSSFRow currentRow=sheet.getRow(r);
		for(int c=0;c<totalCells;c++) {
			XSSFCell cell=currentRow.getCell(c);
			System.out.print(cell.toString()+"\t");
		}
		System.out.println();
	}
	
	workbook.close();
	file.close();
	
	System.out.println("File is created and storeed succesfully");
	
	
	}

}
