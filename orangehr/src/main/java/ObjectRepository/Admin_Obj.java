package ObjectRepository;

import org.openqa.selenium.By;

public class Admin_Obj {
		
	//public By Modules(String Name) {return By.xpath("//span[text()='"+Name+"']");}
	public By TopMenus(String Name) {return By.xpath("//span[text()='Job ']/../../li/span[text()='"+Name+"']/i");}
	
	
	
	
}