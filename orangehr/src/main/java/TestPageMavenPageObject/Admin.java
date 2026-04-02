package TestPageMavenPageObject;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import ObjectRepository.LoginPage_Obj;
import TestData.CommonData;
import UtilPack.BasePge;
import ObjectRepository.Leave_Obj;
import ObjectRepository.Admin_Obj;


public class Admin extends BasePge {

	 BasePge base;
	 Assert asrt;
	 
	 public Admin(WebDriver driver) 
	 {
		super(driver);
		base = new BasePge(driver);
	 }
	 
	 
	/// <summary>
	/// Verify user is able to view the sidebar with the menus
	/// @author Reshma
	/// </summary>
	 public void Admin_TC01() throws InterruptedException {
		 Login login = new Login(driver);
		 LoginPage_Obj LoginPageObj = new LoginPage_Obj();
		 Leave_Obj LeaveObj = new Leave_Obj(); 
		 CommonData CommonData = new CommonData();
		 
		 //Step 1 : Navigate to the "Dashboard" page.
		 login.loginToApplication(CommonData.UserName, CommonData.PassWord);
		 //Thread.sleep(3000);
		 asrt.assertTrue(base.isExists(LoginPageObj.DashBoard("Dashboard")));
		 
		 //Step 2 : Check the sidebar menus.
		 //User should able to view all menus in the sidebar
		 asrt.assertTrue(base.isExists(LeaveObj.MainModule("Admin")));
		 asrt.assertTrue(base.isExists(LeaveObj.MainModule("Leave")));
		 asrt.assertTrue(base.isExists(LeaveObj.MainModule("PIM")));
		 asrt.assertTrue(base.isExists(LeaveObj.MainModule("Time")));
	 }
    
	/// <summary>
	/// Verify user able to view Admin page
	/// @author Reshma
	/// </summary>
	 public void Admin_TC02()
	 {
		 Login login=new Login(driver);
		 LoginPage_Obj Loginpageobj= new LoginPage_Obj();
		 Admin_Obj AdminObj=new Admin_Obj();
		 CommonData commondata= new CommonData();
		 login.loginToApplication(CommonData.UserName, CommonData.PassWord);
		 asrt.assertTrue(base.isExists(Loginpageobj.DashBoard("Dashboard")));
		 //asrt.assertTrue(base.isExists(Admin_Obj.));
		 asrt.assertTrue(base.isExists(AdminObj.TopMenus("Organization ")));
		 
		 
				 
	 }
	 
	 
	 
	 

	
}
