import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PracticeApoche {

	public static void main(String[] args) throws IOException {
				File src=new File("/C://Users//2413639//Downloads//StudentsEnquiryForm 1.xlsx/");
		FileInputStream fis=new FileInputStream(src);
		
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sh1= wb.getSheet("TEST SCENARIO");
		
		
		String strCellValue = sh1.getRow(0).getCell(0).getStringCellValue();
		System.out.println(strCellValue);
		

	}

}
