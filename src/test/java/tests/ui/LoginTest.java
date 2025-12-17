package tests.ui;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.TestDataProvider;

public class LoginTest extends BaseTest {
	
	@Test(dataProvider = "loginData", dataProviderClass=TestDataProvider.class)
	public void validLoginTest(String username,String password) {
		LoginPage login = new LoginPage(getDriver());
		login.login(username, password);
	}

}
