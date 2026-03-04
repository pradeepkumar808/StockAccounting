package ERP.Pages;

import java.awt.RenderingHints.Key;
import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SuppliersPage {
	WebDriver driver;
	
	@FindBy(xpath = "(//a[text()='Suppliers'])[2]") WebElement clickSupplier;
	@FindBy(xpath = "(//a[@data-caption='Add'])[1]") WebElement clickAdd;
	@FindBy(xpath = "//input[@id='x_Supplier_Number']") WebElement supplierNum;
	@FindBy(xpath = "//input[@id='x_Supplier_Name']") WebElement supplierName;
	@FindBy(xpath = "//textarea[@id='x_Address']") WebElement address;
	@FindBy(xpath = "//input[@id='x_City']") WebElement city;
	@FindBy(xpath = "//input[@id='x_Country']") WebElement counTry;
	@FindBy(xpath = "//input[@id='x_Contact_Person']") WebElement contPerson;
	@FindBy(xpath = "//input[@id='x_Phone_Number']") WebElement phNum;
	@FindBy(xpath = "//input[@id='x__Email']") WebElement eMail;
	@FindBy(xpath = "//input[@id='x_Mobile_Number']") WebElement mblNum;
	@FindBy(xpath = "//textarea[@id='x_Notes']") WebElement noTes;
	@FindBy(xpath = "//button[@id='btnAction']") WebElement clickAddBTN;
	@FindBy(xpath = "//button[text()='OK!']") WebElement clickOk;
	@FindBy(xpath = "(//button[text()='OK'])[6]") WebElement clickAlertOk;
	
	@FindBy(xpath = "//button[@data-caption='Search Panel']") WebElement searchPanelBtn;
	@FindBy(xpath = "//input[@id='psearch']") WebElement EntersearchBox;
	@FindBy(xpath = "//button[@id='btnsubmit']") WebElement searchBtn;
	@FindBy(xpath = "//table[@id='tbl_a_supplierslist']") WebElement webTable;
	
	public SuppliersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
		
	}
	
	public boolean SupplierData(String supplier_name,String Address,String City,
			String Country,String contact_person,String phNumber,String Email,String mblNumber,String Notes) throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(this.clickSupplier));
		this.clickSupplier.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(this.clickAdd));
		this.clickAdd.click();
		
		String Expected_num = this. supplierNum.getAttribute("value");
		this.supplierName.sendKeys(supplier_name);
		this.address.sendKeys(Address);
		this.city.sendKeys(City);
		this.counTry.sendKeys(Country);
		this.contPerson.sendKeys(contact_person);
		this.phNum.sendKeys(phNumber);
		this.eMail.sendKeys(Email);
		this.mblNum.sendKeys(mblNumber);
		this.noTes.sendKeys(Notes);
		this.clickAddBTN.sendKeys(Keys.ENTER);;
		
		wait.until(ExpectedConditions.elementToBeClickable(this.clickOk));
		this.clickOk.click();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(this.clickAlertOk));
		this.clickAlertOk.click();
		Thread.sleep(1000);
		
		if(!this.EntersearchBox.isDisplayed()) {
			 wait.until(ExpectedConditions.elementToBeClickable(this.searchPanelBtn));
			 this.searchPanelBtn.click();
		}
		Thread.sleep(2000);
			 wait.until(ExpectedConditions.visibilityOf(this.EntersearchBox));
			 this.EntersearchBox.clear();
			 this.EntersearchBox.sendKeys(Expected_num);
			 this.searchBtn.click();
		
		
		Thread.sleep(2000);
	    String Actual = driver.findElement(By.xpath("//table[@id='tbl_a_supplierslist']/tbody/tr/td[6]/div/span/span")).getText();
	    if(Expected_num.equals(Actual)) {
	    	return true;
	    }
	    else {
			return false;
		}
		
		
	}
	

}