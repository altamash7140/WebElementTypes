// Write a program using Selenium webDriver using webElement methods
// Count number of Links present in Home Page of Halland & Barrette 
// Click fourth Link in the page
// compare the 4th link and display the link that you have clicked
// Store the value in a string

package com.Coforge.WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TagNameLocator {
	int total = 0;

				
		@Test
		public void FindElementById() throws Exception {
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to("https://www.hollandandbarrett.com/");
			Thread.sleep(5000);
			driver.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]")).click();
			
			List<WebElement> allLinks = driver.findElements(By.xpath("a"));
			System.out.println(allLinks.size());
			int linkCount = allLinks.size();
			linkCount = linkCount + allLinks.size();
			System.out.println("NUmber of links : " + linkCount);
			
			for(WebElement ele : allLinks) {
				System.out.println(ele.isDisplayed());
				System.out.println(ele.isEnabled());
				System.out.println(ele.getAttribute("href"));
				System.out.println(ele.isSelected());
				System.out.println(ele.getTagName());
			}
			
			// Click on 4th Link
			WebElement ele = allLinks.get(3);
			
		}

}

