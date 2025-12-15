package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utils.CommonMethods;
public class HomePage {

	
	private By movieName =By.xpath("//div[@class='dds-w-full dds-h-full item-cards']/a/div[2]/h5");
	
	
	
	public void bookTicket()
	{
	List<WebElement> Movies=	CommonMethods.findElements(movieName);
	
	System.out.println(Movies.size());
	for(int i=0;i<Movies.size();i++)
	{
	String name=Movies.get(i).getText();	System.out.println(name);
	if(name.equalsIgnoreCase("Annagaru Vostaru"))
	{
		Movies.get(i).click();
	}
	}

	}
}
