package assginiment;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DDT.ReadDataFromExcel;

public class Assginiment3 {
	@DataProvider(name = "assgin1")
	public Object[][] data() throws EncryptedDocumentException, IOException{
		Object[][] data = ReadDataFromExcel.readMultipleData("C:\\Users\\NAMAN\\Downloads\\Assigniment.xlsx", "Sheet2");
		return data;
	}
	
	@Test(dataProvider = "assgin1")
	public void main(String str1,String str2) {
		System.out.println(reverse(str1));
		System.out.println(reverse(str2));
	}

	private String reverse(String str1) {
		String rev ="";
		for(int i=str1.length()-3;i>=0;i--) {
			rev+=str1.charAt(i)+"";
		}
		return rev;
	}

}
