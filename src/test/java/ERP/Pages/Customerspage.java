package ERP.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Customerspage {
	WebDriver driver;
	@FindBy(xpath = "(//a[text()='Customers'])[2]") WebElement clickCustomer;
	@FindBy(xpath = "(//a[@data-caption='Add'])[1]") WebElement clickAdd;
	@FindBy(xpath = "//input[@id='x_Customer_Number']") WebElement customerNum;
	@FindBy(xpath = "//input[@id='x_Customer_Name']") WebElement customerName;
	@FindBy(xpath = "//textarea[@id='x_Address']") WebElement Address;
	@FindBy(xpath = "//input[@id='x_City']") WebElement City;
	@FindBy(xpath = "//input[@id='x_Country']") WebElement Country;
	@FindBy(xpath = "//input[@id='x_Contact_Person']") WebElement contactPerson;
	@FindBy(xpath = "//input[@id='x_Phone_Number']") WebElement phoneNum;
	@FindBy(xpath = "//input[@id='x__Email']") WebElement Email;
	@FindBy(xpath = "//input[@id='x_Mobile_Number']") WebElement mblNum;
	@FindBy(xpath = "//input[@id='x_Notes']")  WebElement Notes;
	@FindBy(xpath = "//button[@id='btnAction']") WebElement addBtn;
	
	@FindBy(xpath = "//button[text()='OK!']") WebElement oKBtn;
	@FindBy(xpath = "(//button[text()='OK'])[6]") WebElement AlertOkBtn;
	
	@FindBy(xpath = "//button[@data-caption='Search Panel']")WebElement SearchPanel;
	@FindBy(xpath = "//input[@id='psearch']") WebElement EnterTxtBox;
	@FindBy(xpath = "//button[@id='btnsubmit']") WebElement SearchBtn;
	
	@FindBy(xpath = "//table[@id='tbl_a_customerslist']") WebElement webTable;
	
	public Customerspage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public boolean CustomerPage_Data(String Customer_name,String Address,
			String City,String Country,String contactPerson,String phNum,String Email,String Mblnum,String Note) throws Throwable {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(this.clickCustomer));
		this.clickCustomer.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(this.clickAdd));
		this.clickAdd.click();
		 String Expected_Num = this.customerNum.getAttribute("value");
		 
		 this.customerName.sendKeys(Customer_name);
		 this.Address.sendKeys(Address);
		 this.City.sendKeys(City);
		 this.Country.sendKeys(Country);
		 this.contactPerson.sendKeys(contactPerson);
		 this.phoneNum.sendKeys(phNum);
		 this.Email.sendKeys(Email);
		 this.mblNum.sendKeys(Mblnum);
		 this.Notes.sendKeys(Note);
		 this.addBtn.sendKeys(Keys.ENTER);;
		 
		 wait.until(ExpectedConditions.elementToBeClickable(this.oKBtn));
		 this.oKBtn.click();
		 Thread.sleep(2000);
		 wait.until(ExpectedConditions.elementToBeClickable(this.AlertOkBtn));
		 this.AlertOkBtn.click();
		 Thread.sleep(1000);
		 
		 if(!this.EnterTxtBox.isDisplayed()) {
			 wait.until(ExpectedConditions.elementToBeClickable(this.SearchPanel));
		 this.SearchPanel.click();
		 }
		 Thread.sleep(1000);
		 
		 wait.until(ExpectedConditions.elementToBeClickable(this.SearchPanel));
		 this.EnterTxtBox.clear();
		 this.EnterTxtBox.sendKeys(Expected_Num);
		 this.SearchBtn.click();
		 
		// wait.until(ExpectedConditions.visibilityOf(this.webTable));
		 Thread.sleep(1000);
		 String Actual_Num = driver.findElement(By.xpath("//table[@id='tbl_a_customerslist']/tbody/tr/td[5]/div/span/span")).getText();
		 if(Expected_Num.equals(Actual_Num)) {
			 return true;
		 }
		 else {
			return false;
		}
		 
			 
		 
		
	}
	
	
	

}