package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.InventoryPage;
import pagepkg.OverviewPage;
import pagepkg.SauceLoginPage;
import pagepkg.YourCartPage;
import pagepkg.YourInformPage;

public class OverviewTest extends BaseClass {

	@Test
	public void finishSetup() throws InterruptedException
	{
		SauceLoginPage login=new SauceLoginPage(driver);
		login.setValues("standard_user", "secret_sauce");
		login.login();
		
		InventoryPage of=new InventoryPage(driver);
		of.clickAddtoCart();
		of.clickCartIcon();
		
		YourCartPage ob=new YourCartPage(driver);
		ob.yourCrtTxt();
		Thread.sleep(5000);
		ob.chckoutBtn();
		
		YourInformPage od=new YourInformPage(driver);
		od.enterFstNm("Arya");
		od.enterLstNm("Mohan");
		od.enterPostCd("123456");
		Thread.sleep(5000);
		od.clickContinue();
		
		OverviewPage ot=new OverviewPage(driver);
		ot.clickFinish();
	}
	
}
