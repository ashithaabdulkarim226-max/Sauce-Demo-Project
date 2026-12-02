package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.SauceLoginPage;

public class SauceLoginTest extends BaseClass {
	
		@Test(priority=1)
		public void validLogin()
		{
			SauceLoginPage ob=new SauceLoginPage(driver);
			
			String expTitle="Swag Labs";
			String actTitle=driver.getTitle();
			Assert.assertEquals(expTitle, actTitle);
			System.out.println(actTitle);
			
			ob.setValues("visual_user", "secret_sauce");
			ob.login();
			ob.logout();
			
		}	
		@Test(priority=2)
		public void invalidLogin()
		{
			SauceLoginPage ob=new SauceLoginPage(driver);
			ob.setValues("error_user","123abc");
			ob.login();
		}
	
	

}
