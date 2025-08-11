package Day12;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssertion {

@Test(priority=1)	
	void testTile() 
	{
		String act_title="opencart";
		String exp_title="opencart";
//		if(!act_title.equals(act_title)) {
//			System.out.println("test failed");
//		}
//		else {
//			System.out.println("test passed");
//		}	
	Assert.assertEquals(act_title,exp_title);

	//two types of assertions are there 
	
//1)kinds of assertions
	
//1.
//2.
//3.
	
	
	
	}
}
