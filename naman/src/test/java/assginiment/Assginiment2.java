package assginiment;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import DDT.ReadDataFromExcel;

public class Assginiment2 {

	@DataProvider(name = "assgin1")
	public Object[][] data() throws EncryptedDocumentException, IOException{
		Object[][] data = ReadDataFromExcel.readMultipleData("C:\\Users\\NAMAN\\Downloads\\Assigniment.xlsx", "Sheet1");
		return data;
	}
	
	@Test(dataProvider = "assgin1")
	public void main(String num1,String num2) {
		System.out.println( isEven(Double.parseDouble(num1))?num1+" is Even":num1+" is Odd");
	    System.out.println( isEven(Double.parseDouble(num2))?num2+" is Even":num2+" is Odd");
	}

	private boolean isEven(double double1) {
		if(double1%2==0)
			return true;
		return false;
	}
}
