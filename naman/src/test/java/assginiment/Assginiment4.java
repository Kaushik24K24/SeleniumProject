package assginiment;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DDT.ReadDataFromExcel;

public class Assginiment4 {
	@DataProvider(name = "assgin1")
	public Object[][] data() throws EncryptedDocumentException, IOException{
		Object[][] data = ReadDataFromExcel.readMultipleData("C:\\Users\\NAMAN\\Downloads\\Assigniment.xlsx", "Sheet3");
		return data;
	}
	
	@Test(dataProvider = "assgin1")
	public void main(String num1,String num2) {
		System.out.println(removeCons(num1));
		System.out.println(removeCons(num1));
	}

	private String removeCons(String num1) {
		String res=num1.charAt(0) +"";
		char prev=num1.charAt(0);
		for(int i=1;i<num1.length();i++) {
			if(prev==num1.charAt(i)) {
				continue;
			}
			res+=num1.charAt(i);
			prev=num1.charAt(i);
		}
		
		return res;
	}

}
