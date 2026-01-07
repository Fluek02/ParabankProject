package webdriver;

import org.testng.annotations.Test;


import pages.RegisterPage;

public class SignupSuccess extends BaseClass{

	@Test
	public void RegisterFunctionPass() throws InterruptedException {

		RegisterPage register = new RegisterPage();
		register.RegisterFunction("a", "a", "a", "a", "a", "a", "a", "a", "Bryan", "pass123", "pass123");
		Thread.sleep(2000);
	}

}
