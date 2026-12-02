package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceLoginPage {
	WebDriver driver;
	
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement loginButton;
	
	@FindBy(xpath="//*[@id=\"login_button_container\"]/div/form/div[3]/h3")
	WebElement errorMsg;
	
	@FindBy(id="react-burger-menu-btn")
	WebElement menu;
	
	@FindBy(id="logout_sidebar_link")
	WebElement logout;
	
	public SauceLoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
    public void setValues(String usernm,String passwrd)
    {
    	username.clear();
    	password.clear();
    	
    	username.sendKeys(usernm);
    	password.sendKeys(passwrd);
    }
   
    public void login()
    {
    	loginButton.click();
    }
    public void logout()
    {
    	menu.click();
    	logout.click();
    }
    
    
}
