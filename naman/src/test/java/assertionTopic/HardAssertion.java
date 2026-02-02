package assertionTopic;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class HardAssertion {
	@Test
	public void main() {
		String expected_url ="https://opensource-demo.orangehrmlive.com/";
		String actual_url ="https://opensource-demo.orangehrmlive.com/";
		//assertEquals(expected_url, actual_url);
		assertEquals(actual_url, expected_url, "Both url is not same");
		System.out.println("both url is same");
		
		//assertNotEquals(actual_url,expected_url,"Both url is same");
		
		int a=10;
		int b=1;
//		assertTrue(a==b, "a and b is not same");
//		System.out.println("a and b is same");
		
		assertFalse(a==b, "a and b is same");
		System.out.println("a and b is not same");
		
		String str =null;
		String str1 ="data";
		assertNull(str, "str is not null");
		System.out.println("str is null");
		
		assertNotNull(str1, "str1 is null");
		System.out.println("str1 contains data");
	}

}
