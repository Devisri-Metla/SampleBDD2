package testng;

import org.testng.annotations.Test;   

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HRMtest {
	WebDriver d;
    @BeforeTest
    public void open() {
        WebDriverManager.chromedriver().setup();
        d = new ChromeDriver();
        d.manage().window().maximize();
        d.get("https://www.saucedemo.com/");
        System.out.println("website Opened");
    }
    
    @Test
    public void demo() {
    	d.findElement(By.id("user-name")).sendKeys("locked_out_user");
        d.findElement(By.id("password")).sendKeys("secret_sauce");
        d.findElement(By.id("login-button")).click();
        System.out.println("Logged in");	
    }
    
    @AfterTest
    public void close() {
    	System.out.println("Browser closed");
    }

}
