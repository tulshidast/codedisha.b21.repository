package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginSucessPage;

public class VerifyValidLogin extends BaseTest {

	@Test(priority = 1)
	public void verifyValidLoginTest() {
		HomePage homePage = new HomePage();
		LoginSucessPage loginSucessPage = new LoginSucessPage();

		homePage.doLogin("Admin", "admin@123");
		String loginMsg = loginSucessPage.getLoginSuccessMsg();
		Assert.assertEquals(loginMsg, "Login Successfully", "User not logged in successfully");
	}

}
