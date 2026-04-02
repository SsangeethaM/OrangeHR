package OrangeJavaSelenium;

import org.testng.annotations.Test;
import TestPageMavenPageObject.Admin;

import TestPageMavenPageObject.Login;
import UtilPack.BaseTest;

public class Admin_Test extends BaseTest 
{		
	@Test()
	public void TC01_Admin() throws Exception 
	{	
		Admin admin=new Admin(getDriver());
		admin.Admin_TC01();
		
		
		
	}
}
