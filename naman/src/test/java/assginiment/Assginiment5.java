package assginiment;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DDT.ReadDataFromExcel;

public class Assginiment5 {
	@DataProvider(name = "assgin1")
	public Object[][] data() throws EncryptedDocumentException, IOException{
		Object[][] data = ReadDataFromExcel.readMultipleData("C:\\Users\\NAMAN\\Downloads\\Assigniment.xlsx", "Sheet4");
		return data;
	}
	
	@Test(dataProvider = "assgin1")
	public void main(String num1,String num2) {
		System.out.println(distnict(num1));
		System.out.println(distnict(num2));
	}

	private String distnict(String num1) {
		String res="";
		upperLoop:
		for(int i=0;i<num1.length()-2;i++) {
			for(int j=i+1;j<num1.length()-1;j++) {
				if(num1.charAt(i)==num1.charAt(j))
					continue upperLoop;
			}
			res+=num1.charAt(i);
		}
		return res;
	}

}
