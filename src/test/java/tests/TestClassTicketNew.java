package tests;

import java.util.HashMap;

import org.testng.annotations.Test;

import base.NewBaseTest;
import pages.HomePage;

public class TestClassTicketNew extends NewBaseTest {

	
	@Test
	public void getMovieNames()
	{
	HomePage obj1=new HomePage();
	obj1.bookTicket();
	}
}
