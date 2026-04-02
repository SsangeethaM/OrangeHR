package ObjectRepository;

import org.openqa.selenium.By;

public class Leave_Obj {
		
	public By MainModule(String Name) {return By.xpath("//span[text()='"+Name+"']");}
	public By LeaveSubModules(String Text) {return By.xpath("//a[text()='"+Text+"']");}
	
	
	
	
}