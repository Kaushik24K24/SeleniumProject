package assginiment;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DDT.ReadDataFromExcel;

public class Assginiment6 {
	@DataProvider(name = "assgin1")
	public Object[][] data() throws EncryptedDocumentException, IOException{
		Object[][] data = ReadDataFromExcel.readMultipleData("C:\\Users\\NAMAN\\Downloads\\Assigniment.xlsx", "Sheet5");
		return data;
	}
	
	@Test(dataProvider = "assgin1")
	public void main(String str1,String str2) {
		System.out.println(lastName(str1));
		System.out.println(lastName(str2));
	}

	private String lastName(String str1) {
       int space = str1.indexOf(' ');
		return str1.substring(space+1);
	}

}
