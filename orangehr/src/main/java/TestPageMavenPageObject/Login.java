package TestPageMavenPageObject;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import ObjectRepository.LoginPage_Obj;
import TestData.CommonData;
import UtilPack.BasePge;

public class Login extends BasePge {

	 BasePge base;
	 Assert asrt;
	 
	 public Login(WebDriver driver) 
	 {
		super(driver);
		base = new BasePge(driver);
	 }
    
  
	public void loginToApplication(String UserName, String PassWord) 
	{
		    
		   LoginPage_Obj LoginPageObj = new LoginPage_Obj();
		   CommonData commonData = new CommonData();
		   
		   base.buttonClick(LoginPageObj.LoginTxtField("username"));
		   		    
		    base.setData(LoginPageObj.LoginTxtField("username"), UserName);
		    base.setData(LoginPageObj.LoginTxtField("password"), PassWord);
			base.buttonClick(LoginPageObj.LoginButton("submit"));
				
	}
	
}
