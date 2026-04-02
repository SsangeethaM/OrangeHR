package OrangeJavaSelenium;

import org.testng.annotations.Test;

import TestPageMavenPageObject.Leave;
import TestPageMavenPageObject.Login;
import UtilPack.BaseTest;

public class Leave_Test extends BaseTest 
{		
	@Test()
	public void TC01_Leave() throws Exception 
	{	
		Leave leave=new Leave(getDriver());
		leave.Leave_TC01();
		
	}
	@Test()
	public void TC02_Leave() throws Exception 
	{	
		Leave leave=new Leave(getDriver());
		leave.Leave_TC02();
	}
}
