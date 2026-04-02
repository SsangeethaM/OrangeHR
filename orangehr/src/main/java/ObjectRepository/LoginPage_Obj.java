package ObjectRepository;

import org.openqa.selenium.By;

public class LoginPage_Obj {
	//TxtFields	
	public By LoginTxtField(String value) {return By.xpath("//input[@name='"+value+"']");}
	
	
	//Btn
	public By LoginButton(String text) { return By.xpath("//button[@type='"+text+"']"); } 
	
	//Elmnt
	
	public By DashBoard(String Dboard) { return By.xpath("//h6[text()='"+Dboard+"']"); } 
	
	
}