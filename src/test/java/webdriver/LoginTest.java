package webdriver;

import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest extends BaseClass{
	@Test
	public void LoginSuccessTest() throws InterruptedException {

		LoginPage UserPass = new LoginPage();
		UserPass.LoginFunction("Bryan1", "pass123");

	}

	@Test
	public void LoginFailureTest() throws InterruptedException {

		LoginPage UserFail1 = new LoginPage();
		UserFail1.LoginFunction("", "");
		Thread.sleep(2000);

		String expMsg = "Please enter a username and password.";
		UserFail1.MessageValidation(expMsg);
	}
}
