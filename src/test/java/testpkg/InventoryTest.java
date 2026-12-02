package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.InventoryPage;
import pagepkg.SauceLoginPage;

public class InventoryTest extends BaseClass {
	
	@Test
	public void inventoryActions()
	{
		SauceLoginPage login=new SauceLoginPage(driver);
		login.setValues("standard_user", "secret_sauce");
		login.login();
		
		InventoryPage ob=new InventoryPage(driver);
		
		String actUrl=driver.getCurrentUrl();
		System.out.println(actUrl);
		String expUrl="https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(actUrl, expUrl,"URL not matching");
		
		ob.getProductsText();
		ob.clickAddtoCart();
		ob.clickCartIcon();
	}

}
