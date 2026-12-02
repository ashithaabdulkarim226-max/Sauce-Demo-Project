package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.InventoryPage;
import pagepkg.SauceLoginPage;
import pagepkg.YourCartPage;

public class YourCartTest extends BaseClass{
	
	@Test
	public void yourCartActions()
	{
		SauceLoginPage login=new SauceLoginPage(driver);
		login.setValues("standard_user", "secret_sauce");
		login.login();
		
		InventoryPage of=new InventoryPage(driver);
		of.clickAddtoCart();
		of.clickCartIcon();
		
		YourCartPage ob=new YourCartPage(driver);
		ob.yourCrtTxt();
		ob.chckoutBtn();
	}

}
