package OrangeJavaSelenium;

import org.testng.annotations.Test;

import TestPageMavenPageObject.Login;
import UtilPack.BaseTest;

public class Login_Test extends BaseTest 
{		
	@Test()
	public void TC01_Login() throws Exception 
	{	
		Login login = new Login(getDriver());
		login.loginToApplication("ohead@abtravels.com","abtravelsAdmin@123");			
	}
}
