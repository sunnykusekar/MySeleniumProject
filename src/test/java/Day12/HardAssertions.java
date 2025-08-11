package Day12;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {
	
@Test(priority=1)
	void test() {
	Assert.assertEquals("2", "2");
	}
@Test(priority=2)
void test1() {
Assert.assertNotEquals("2", "3");
Assert.fail();
}
	//Assert.assertTrue(1==2);

	
}
