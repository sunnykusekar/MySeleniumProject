package Day12;

import org.testng.annotations.Test;

public class PaymentTests {
@Test(priority=1,groups= {"functional"})
	void paymentInRupees() {
		System.out.println("Payment in rupee...");
	}
@Test(priority=2,groups= {"functional"})
void paymentInDollars() {
	System.out.println("Payment in Dollars...");

}
}
