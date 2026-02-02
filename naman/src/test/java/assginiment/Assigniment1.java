package assginiment;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DDT.ReadDataFromExcel;

public class Assigniment1 {

	@DataProvider(name = "assgin1")
	public Object[][] data() throws EncryptedDocumentException, IOException{
		Object[][] data = ReadDataFromExcel.readMultipleData("C:\\Users\\NAMAN\\Downloads\\Assigniment.xlsx", "Sheet1");
		return data;
	}
	
	@Test(dataProvider = "assgin1")
	public void main(String num1,String num2) {
	    System.out.println( isPrime((int)Double.parseDouble(num1))?(int)Double.parseDouble(num1):"");
	    System.out.println( isPrime((int)Double.parseDouble(num2))?(int)Double.parseDouble(num2):"");
	}

	private boolean isPrime(int int1) {
		for(int i=2;i<=int1/2;i++) {
			if(int1%i==0)
				return false;
		}
		return true;
		
	}
}
