package com.Coforge.WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PartialLinkTextDemo {
	WebDriver driver;

	@BeforeTest
	public void setup() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void linkTest() throws Exception {
		driver.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]")).click();
		driver.findElement(By.partialLinkText("vitamins")).click();
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount = links.size();
		System.out.println("NUmber of links : " + linkCount);
		for(int i = 1; i<links.size(); i++) {
			System.out.println(links.get(i).getText());
			
			String str = links.get(i).getText();
			String str1 = "vitamins";
			if(str == str1) {
				driver.findElement(By.linkText("vitamins")).click();
			}
		}
		
	}

	@AfterTest
	public void teardown() {
		driver.quit();
	}
}
