package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {
	public static String[] readSingleData() throws EncryptedDocumentException, IOException{
		FileInputStream fis = new FileInputStream("D:\\Qspider\\dataToExcel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("Sheet1");
		String userName =sheet.getRow(0).getCell(0).toString();
		String password =sheet.getRow(0).getCell(1).toString();
		String[] data = new String[2];
		data[0]=userName;
		data[1]=password;
		return data;
	}

	public static String[][] readMultipleData(String path,String sheetName) throws EncryptedDocumentException, IOException{
		FileInputStream fis =new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetName);
		int rows = sheet.getPhysicalNumberOfRows();
		int coloumn=sheet.getRow(0).getPhysicalNumberOfCells();
		String[][] data = new String[rows][coloumn];
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<coloumn;j++) {
				data[i][j]=sheet.getRow(i).getCell(j).toString();
			}
		}
		
		for(int i =0;i<rows;i++) {
			for(int j=0;j<coloumn;j++) {
			//	System.out.println(data[i][j]+" ");
			}
			//System.out.println();
		}	
		return data;
	}
	
	
}