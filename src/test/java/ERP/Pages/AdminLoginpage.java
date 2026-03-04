package ERP.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminLoginpage {
	
	WebDriver driver;
	
	@FindBy(xpath = "//input[@id='username']") WebElement txtusername;
	@FindBy(xpath = "//input[@id='password']") WebElement txtpassword;
	@FindBy(xpath = "//button[@id='btnsubmit']") WebElement btnlogibn;
	@FindBy(xpath = "//button[@id='btnreset']")  WebElement btnReset;
	
	//define constructor
	
	public AdminLoginpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void login(String user, String pwd) {
		
		txtusername.clear();
		txtusername.sendKeys(user);
		txtpassword.clear();
		txtpassword.sendKeys(pwd);
		btnlogibn.click();
	}

}
