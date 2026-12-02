package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YourInformPage {
	
	WebDriver driver;
    
	@FindBy(id="first-name")
	WebElement fstName;
	
	@FindBy(id="last-name")
	WebElement lstName;
	
	@FindBy(id="postal-code")
	WebElement postCode;
	
	@FindBy(id="continue")
	WebElement continueBtn;
	
	
	public YourInformPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public void enterFstNm(String fstNm)
	{
		fstName.sendKeys(fstNm);
	}
	public void enterLstNm(String lstNm)
	{
		lstName.sendKeys(lstNm);
	}
	public void enterPostCd(String postCd)
	{
		postCode.sendKeys(postCd);
	}
	
	
	
	public void clickContinue()
	{
		continueBtn.click();
	}
}
