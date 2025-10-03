package org.bank;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AxisBank {

public static void main(String[] args) throws InterruptedException, AWTException {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	
//	Actions:c
	Actions a = new Actions(driver);
//	actions --> perform ();
	WebElement acc = driver.findElement(By.id("nav-link-accountList"));
	a.moveToElement(acc).perform();
	
//	element2
//	a.doubleClick(element2).perform();
	
//	a.contextClick(element3).perform();
	
	driver.get("https://demo.guru99.com/test/drag_drop.html");
	WebElement dr = driver.findElement(By.xpath("//a[text()=' BANK ']"));
	
	WebElement dg = driver.findElement(By.id("bank"));
	a.dragAndDrop(dr, dg).perform();
	
	
	
//	Robot:class
//	editable text box , file uploads
	driver.get("https://www.google.com");
	Robot r = new Robot();
	WebElement gm = driver.findElement(By.xpath("//a[text()='Gmail']"));
	a.contextClick(gm).perform();//right click
	
//	KeyEvent:class
//	vk_TAB
//	r.keyPress(KeyEvent.VK_DOWN);
//	r.keyRelease(KeyEvent.VK_DOWN);
	
	for (int i = 1; i <=3; i++) {
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
	}
	
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

}