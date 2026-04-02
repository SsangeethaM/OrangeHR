package TestPageMavenPageObject;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import ObjectRepository.Leave_Obj;
import ObjectRepository.LoginPage_Obj;
import TestData.CommonData;
import UtilPack.BasePge;

public class Leave extends BasePge {

	 BasePge base;
	 Assert asrt;
	 
	 public Leave(WebDriver driver) 
	 {
		super(driver);
		base = new BasePge(driver);
	 }
	 
	 
	/// <summary>
	/// Verify user able to view leave list
	/// @author Appu
	/// </summary>
	 public void Leave_TC01() throws InterruptedException {
		 Login login = new Login(driver);
		 LoginPage_Obj LoginPageObj = new LoginPage_Obj();
		 CommonData CommonData = new CommonData();
		 
		 //Step 1 : Navigate to the "Dashboard" page.
		 login.loginToApplication(CommonData.UserName, CommonData.PassWord);
		 //Thread.sleep(3000);
		 asrt.assertTrue(base.isExists(LoginPageObj.DashBoard("Dashboard")));
		 
		 
	 }
	 	
	 
		/// <summary>
		/// Verify "Apply" option in the leave module.
		/// @author Appu
		/// </summary>
  
	 public void Leave_TC02() throws InterruptedException {
		 Login login = new Login(driver);
		 LoginPage_Obj LoginPageObj = new LoginPage_Obj();
		 Leave_Obj LeaveObj = new Leave_Obj();
		 CommonData CommonData = new CommonData();
		 
		 //Step 1 : Navigate to the "Dashboard" page.
		 login.loginToApplication(CommonData.UserName, CommonData.PassWord);
		 //Thread.sleep(3000);
		 asrt.assertTrue(base.isExists(LoginPageObj.DashBoard("Dashboard")));
		 
		 //Step 2: Click Leave module from the sidebar.
		 //User should able to view all sub-modules in the Leave page.
		 base.buttonClick(LeaveObj.MainModule("Leave"));
		 asrt.assertTrue(base.isExists(LeaveObj.LeaveSubModules("Apply")));
		 asrt.assertTrue(base.isExists(LeaveObj.LeaveSubModules("My Leave")));
		 asrt.assertTrue(base.isExists(LeaveObj.MainModule("Entitlements ")));
		 asrt.assertTrue(base.isExists(LeaveObj.MainModule("Reports ")));
		 asrt.assertTrue(base.isExists(LeaveObj.MainModule("Configure ")));
		 asrt.assertTrue(base.isExists(LeaveObj.LeaveSubModules("Leave List")));
		 asrt.assertTrue(base.isExists(LeaveObj.LeaveSubModules("Assign Leave")));		 
	 }

	
}
