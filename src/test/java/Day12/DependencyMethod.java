package Day12;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethod {

//dependancy method
	

//opemapp
//login --->(login method depends on open method)
//advsearch --->(adserearch depends on login method)
//logout -->(depends on the adsearch)
	@Test(priority=1)
	void openqpp() {
		Assert.assertTrue(false); //harda sserton
	}	
	@Test(priority=2, dependsOnMethods= {"openapp"})
	void login() {
		Assert.assertTrue(true); //harda sserton
	}
	@Test(priority=3,dependsOnMethods= {"login"})
	void adsearch() {
		Assert.assertTrue(true); //harda sserton
	}
	
	@Test(priority=4,dependsOnMethods= {"adsearch","openapp"})
	void logout() {
		Assert.assertTrue(true); //harda sserton
	}
}
