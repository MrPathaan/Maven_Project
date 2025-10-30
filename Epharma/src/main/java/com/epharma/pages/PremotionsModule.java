package com.epharma.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PremotionsModule {
@Test
public void FB() {
	WebDriver driver=new ChromeDriver();
	driver.get("https://fb.com");
	driver.quit();
}
	
}
