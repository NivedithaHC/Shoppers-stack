package AdminTest;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Admin_Account_Login {
	public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "./Software/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        
        // Open ShoppersStack website
        driver.get("https://www.shoppersstack.com/");
        
        // Click on Login button
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        Thread.sleep(1000);
        driver.get("https://www.shoppersstack.com/user-signin");
    	JavascriptExecutor js=(JavascriptExecutor) driver;
    	for(int i=0; i<3; i++)
    	{
    		js.executeScript("window.scrollBy(0,500)");
    		Thread.sleep(2000);
    	}
    	//for(int j=0; j<3; j++)
    	//{
    		//js.executeScript("window.scrollBy(0,-500)");
    		//Thread.sleep(2000);
    	//}
    
        
        // Click on Admin Create Account
        driver.findElement(By.xpath("//a[text() ='Create Admin Account']")).click();
        
        // Fill Registration Form
        driver.findElement(By.name("first name")).sendKeys("sindureddy");
        driver.findElement(By.name("Last Name")).sendKeys("M P");
        driver.findElement(By.name("Female")).click();
        driver.findElement(By.name("Phone Number")).sendKeys("8108284609");
        driver.findElement(By.name("Email Address")).sendKeys("sindum08@gmail.com");
        driver.findElement(By.name("Password")).sendKeys("Sindut@123");
        driver.findElement(By.name("Confirm Password")).sendKeys("Sindut@123");
        WebElement countryDropdown = driver.findElement(By.xpath("//select[contains(@name, 'Country')]"));
        Select country = new Select(countryDropdown);
        country.selectByVisibleText("India");
        WebElement stateDropdown = driver.findElement(By.xpath("//select[contains(@name, 'State')]"));
        Select state = new Select(stateDropdown);
        state.selectByVisibleText("Karnataka");
        WebElement cityDropdown = driver.findElement(By.xpath("//select[contains(@name, 'City')]"));
        Select city = new Select(cityDropdown);
        city.selectByVisibleText("Bengaluru");
        driver.findElement(By.xpath("//button[text()='Register']")).click();
        driver.get("https://www.shoppersstack.com/");
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        Thread.sleep(1000);
        driver.get("https://www.shoppersstack.com/user-signin");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[text()='Admin Login']")).click();
        
        // Login as Admin
        driver.findElement(By.name("Email")).sendKeys("sindum08@gmail.com");
        
        driver.findElement(By.name("Password")).sendKeys("Sindut@123");
        driver.findElement(By.xpath("//span[text()='Login']")).click();
        //driver.get("https://www.shoppersstack.com/");
        driver.findElement(By.xpath("//div[@class = 'MuiAvatar-root MuiAvatar-circular MuiAvatar-colorDefault css-bjoz8z']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class = 'MuiListItemIcon-root css-1f8bwsm']")).click();
       
  }
}
