package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class InventoryPage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement productsTxt;
	
	@FindBy(name="add-to-cart-sauce-labs-backpack")
	WebElement addTocartBtn;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cartIcon;
	
	public InventoryPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public String getCurrentUrl()
	{
		return driver.getCurrentUrl();
	}
	
	public String getProductsText()
	{
		return productsTxt.getText();
	}
	
	public void clickAddtoCart()
	{
		addTocartBtn.click();
	}
	
	public void clickCartIcon()
	{
		cartIcon.click();
	}

	

}
