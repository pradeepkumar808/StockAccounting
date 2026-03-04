package drivenFactory;

import java.security.PublicKey;

import org.junit.jupiter.api.Test;

import ERP.Pages.Customerspage;
import ERP.Pages.SuppliersPage;

import utils.Baseclass;
import utils.ExcelFileUtil;

public class AppTest extends Baseclass{
	String inputpath = "./DataTables/Copy of ERPData.xlsx";
	String supplierpath = "./DataTables/supplierResult.xlsx";
	String customerpath = "./DataTables/customerResult.xlsx";
	
	
	@org.testng.annotations.Test(priority = 0)
	public void StartSupplier() throws Throwable {
		ExcelFileUtil xl = new ExcelFileUtil(inputpath);
		int Rc = xl.rowCount("suppliers");
		
		for(int i=1;i<=Rc;i++) {
			String sname = xl.getCellData("suppliers", i, 0);
			String Address = xl.getCellData("suppliers", i, 1);
			String city = xl.getCellData("suppliers", i, 2);
			String country = xl.getCellData("suppliers", i, 3);
			String cperson = xl.getCellData("suppliers", i, 4);
			String phnum = xl.getCellData("suppliers", i, 5);
			String email = xl.getCellData("suppliers", i, 6);
			String Mnum = xl.getCellData("suppliers", i, 7);
			String notes = xl.getCellData("suppliers", i, 8);
			
			SuppliersPage sup = new SuppliersPage(driver);
			boolean res = sup.SupplierData(sname, Address, city, country, cperson, phnum, email, Mnum, notes);
			if(res) {
				xl.setCellData("suppliers", i, 9, "Pass", supplierpath);
				test.pass("Suppler Added Success");
			}
			else {
				xl.setCellData("suppliers", i, 9, "Fail", supplierpath);
				test.fail("Suppler Added UnSuccess");
			}
		
	}
	

}
	@org.testng.annotations.Test(priority = 1)
	public void startCustomer()throws Throwable {
		ExcelFileUtil xl = new ExcelFileUtil(inputpath);
		int Rc = xl.rowCount("Customers");
		
		for(int i=1;i<=Rc;i++) {
			String cname = xl.getCellData("Customers", i, 0);
			String Address = xl.getCellData("Customers", i, 1);
			String city = xl.getCellData("Customers", i, 2);
			String country = xl.getCellData("Customers", i, 3);
			String cperson = xl.getCellData("Customers", i, 4);
			String phnum = xl.getCellData("Customers", i, 5);
			String email = xl.getCellData("Customers", i, 6);
			String Mnum = xl.getCellData("Customers", i, 7);
			String notes = xl.getCellData("Customers", i, 8);
			
			Customerspage cus = new Customerspage(driver);
			boolean res = cus.CustomerPage_Data( cname, Address, city, country, cperson, phnum, email, Mnum, notes);
			if(res) {
				xl.setCellData("Customers", i, 9, "Pass", customerpath);
				test.pass("Customer Added Success");
			}
			else {
				xl.setCellData("Customers", i, 9, "Fail", customerpath);
				test.fail("customer Added UnSuccess");
			}
		
	}
}
	

}