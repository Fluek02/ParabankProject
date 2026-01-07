package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import webdriver.BaseClass;

public class RegisterPage {
	WebDriver driver = BaseClass.driver;

	public void RegisterFunction(String Firstname, String Lastname, String Address, String City, String State, String Zipcode, String Phonenum, String SecurityNum, String Username, String Password, String CPassword)
			throws InterruptedException {

		WebElement registerLink = driver.findElement(By.xpath("//a[text()='Register']"));
		registerLink.click();

		WebElement firstName = driver.findElement(By.id("customer.firstName"));
		firstName.sendKeys(Firstname);

		WebElement lastName = driver.findElement(By.id("customer.lastName"));
		lastName.sendKeys(Lastname);

		WebElement address = driver.findElement(By.id("customer.address.street"));
		address.sendKeys(Address);

		WebElement city = driver.findElement(By.id("customer.address.city"));
		city.sendKeys(City);

		WebElement state = driver.findElement(By.id("customer.address.state"));
		state.sendKeys(State);
		
		WebElement zipcode = driver.findElement(By.id("customer.address.zipCode"));
		zipcode.sendKeys(Zipcode);

		WebElement phoneNum = driver.findElement(By.id("customer.phoneNumber"));
		phoneNum.sendKeys(Phonenum);

		WebElement SSN = driver.findElement(By.id("customer.ssn"));
		SSN.sendKeys(SecurityNum);

		WebElement userName = driver.findElement(By.id("customer.username"));
		userName.sendKeys(Username);

		WebElement passWord = driver.findElement(By.id("customer.password"));
		passWord.sendKeys(Password);

		WebElement passConfirm = driver.findElement(By.id("repeatedPassword"));
		passConfirm.sendKeys(CPassword);

		WebElement registerBtn = driver.findElement(By.xpath("//input[@value='Register']"));
		registerBtn.click();

	}
}
