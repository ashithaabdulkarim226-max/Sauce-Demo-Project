package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.InventoryPage;
import pagepkg.SauceLoginPage;
import pagepkg.YourCartPage;
import pagepkg.YourInformPage;

public class YourInformTest extends BaseClass {
	
	@Test
	public void InformationFilling() throws InterruptedException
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
		
		YourInformPage od=new YourInformPage(driver);
		od.enterFstNm("Arya");
		od.enterLstNm("Mohan");
		od.enterPostCd("123456");
		od.clickContinue();
	}

}
