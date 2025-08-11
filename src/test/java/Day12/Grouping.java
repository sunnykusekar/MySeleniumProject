package Day12;

import org.testng.annotations.Test;

public class Grouping {
//class1 -- m1,m2,m3
//class2 ---m4,m5,m6
//class3 ---m7,m8,m9
	
	//sanity
	//regression
	//functional
	
@Test(priority=1,groups= {"sanity"})	
	void loginByemail() {
		System.out.println("This is login by email..");
	}
@Test(priority=2,groups= {"sanity"})	
void loginByTwitter() {
	System.out.println("This is login by twitter..");
}
@Test(priority=3,groups= {"sanity"})	
void loginByFacebook() {
	System.out.println("This is login by Facebook");
}



}
