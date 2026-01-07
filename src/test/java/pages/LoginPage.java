package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import webdriver.BaseClass;

public class LoginPage {
	
	WebDriver driver = BaseClass.driver;
	
	public void LoginFunction(String UsernameVal, String PasswordVal) throws InterruptedException {
		
		WebElement userName = driver.findElement(By.xpath("//input[@name='username']"));
		userName.sendKeys(UsernameVal);
		
		WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		password.sendKeys(PasswordVal);
		
		WebElement loginBtn = driver.findElement(By.xpath("//input[@class='button']"));
		loginBtn.click();
		
	}
	
	public void MessageValidation(String expMsg) {
		
		WebElement message = driver.findElement(By.xpath("//p[@class='error']"));
		String actMsg = message.getText();
		Assert.assertEquals(actMsg, expMsg);
	}
	
}
