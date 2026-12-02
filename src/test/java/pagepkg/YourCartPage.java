package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YourCartPage {
	WebDriver driver;
	
	@FindBy(className="title")
	WebElement yourCarttxt;
	
	@FindBy(id="checkout")
	WebElement checkoutkBtn;
	
	public YourCartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void yourCrtTxt()
	{
		yourCarttxt.getText();
	}
	
	public void chckoutBtn()
	{
		checkoutkBtn.click();
	}
}
