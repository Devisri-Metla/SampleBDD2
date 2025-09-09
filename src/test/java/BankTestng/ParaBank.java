package BankTestng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
public class ParaBank {
	WebDriver d;
    @BeforeTest
    public void open() {
        WebDriverManager.chromedriver().setup();
        d = new ChromeDriver();
        d.manage().window().maximize();
        d.get("https://parabank.parasoft.com/parabank/index.htm");
        System.out.println("website Opened");
    }
    @Test
    public void register() throws InterruptedException {
    	d.findElement(By.linkText("Register")).click();
    	d.findElement(By.id("customer.firstName")).sendKeys("Ishaaa");
    	d.findElement(By.id("customer.lastName")).sendKeys("Srii");
    	d.findElement(By.id("customer.address.street")).sendKeys("new railway colony,y-juction");
    	d.findElement(By.id("customer.address.city")).sendKeys("Vizag");
    	d.findElement(By.id("customer.address.state")).sendKeys("Andhra pradesh");
    	d.findElement(By.id("customer.address.zipCode")).sendKeys("54670");
    	d.findElement(By.id("customer.phoneNumber")).sendKeys("897453218");
    	d.findElement(By.id("customer.ssn")).sendKeys("65789");
    	d.findElement(By.id("customer.username")).sendKeys("ishaasri@gmail.com");
    	d.findElement(By.id("customer.password")).sendKeys("ishaa#4568");
    	d.findElement(By.id("repeatedPassword")).sendKeys("ishaa#4568");
    	d.findElement(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")).click();
    	Thread.sleep(2000);
    	d.findElement(By.linkText("Log Out")).click();
    	Thread.sleep(2000);
    	d.findElement(By.name("username")).sendKeys("ishaasri@gmail.com");
    	d.findElement(By.name("password")).sendKeys("ishaa#4568");
    	d.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input")).click();  
    	Thread.sleep(2000); 	
    }
    @AfterTest
    public void close() throws InterruptedException {
    	System.out.println("registration and login completed..");
    	Thread.sleep(2000);
    	d.quit(); 	
    }
}
