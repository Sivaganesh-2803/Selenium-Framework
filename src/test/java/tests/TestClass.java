package tests;

import java.util.HashMap;

import org.testng.annotations.Test;

import base.NewBaseTest;
import pages.LoginPage;

public class TestClass extends NewBaseTest {
	LoginPage obj1=new LoginPage();
	
	@Test(priority=1)
	public void verifyUserDetails()
	{
		obj1.getUsernameDetails();
	
	}
	@Test(priority=2)
	public void verifyPasswordDetails()
	{
		obj1.getPasswordDetails();
	
	}
	@Test(priority=4)
	public void validateLogin()
	{
		obj1.login("standard_user","secret_sauce");
	
	}
	@Test(priority=3)
	public void invalidLogin()
	{
		obj1.login("standard_u","secret_sauce");
	
	}
}
