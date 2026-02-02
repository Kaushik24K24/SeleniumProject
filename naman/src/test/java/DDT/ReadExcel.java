package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadExcel {
	@Test(enabled = false)
	public void main() throws EncryptedDocumentException, IOException {
		FileInputStream fil = new FileInputStream("C:\\Users\\NAMAN\\Downloads\\dwsCridential.xlsx");
		Workbook wb = WorkbookFactory.create(fil);
		Sheet sh = wb.getSheet("Sheet1");
		System.out.println(sh.getColumnWidth(0));
		String username = sh.getRow(0).getCell(0).toString();
		String pass = sh.getRow(0).getCell(1).toString();
		System.out.println(username);
		System.out.println(pass);
	}
	
	@Test
	public void main2() throws EncryptedDocumentException, IOException {
		FileInputStream fil = new FileInputStream("C:\\Users\\NAMAN\\Downloads\\dwsCridential.xlsx");
		Workbook wb = WorkbookFactory.create(fil);
		Sheet sh = wb.getSheet("Sheet1");
		int row = sh.getPhysicalNumberOfRows();
		String [][] str = new String[row][];
		
		
		for(int i=0;i<row;i++) {
			int coloum = sh.getRow(i).getPhysicalNumberOfCells();
			str[i]=new String[coloum];
			for(int j=0;j<coloum;j++) {
				str[i][j]= sh.getRow(i).getCell(j).toString(); 
			}
		}
		
		System.out.println(Arrays.deepToString(str));
		
		
	}

}
