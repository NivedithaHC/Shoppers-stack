package MerchantTest;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Merchant_Account_Login {
	public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "./Software/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        
        // Open ShoppersStack website
        driver.get("https://www.shoppersstack.com/");
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        Thread.sleep(1000);
        driver.get("https://www.shoppersstack.com/user-signin");
    	JavascriptExecutor js=(JavascriptExecutor) driver;
    	for(int i=0; i<3; i++)
    	{
    		js.executeScript("window.scrollBy(0,500)");
    		Thread.sleep(2000);
    	}
    	driver.findElement(By.xpath("//a[text() ='Create Shopper/ Merchant']")).click();
    	driver.get("https://www.shoppersstack.com/urlhelper");
    	driver.findElement(By.name("Enter Admin Email")).sendKeys("sindum08@gmail.com");
    	
        driver.findElement(By.xpath("//*[@class = 'MuiSvgIcon-root MuiSvgIcon-fontSizeMedium css-vubbuv']")).click();
    	
    	driver.findElement(By.xpath("//span[text() = 'Merchant Signup']")).click();
    	driver.get("https://www.shoppersstack.com/merchant-signup/BENGALURU235526");
    	
    	
    	driver.findElement(By.name("firstName")).sendKeys("Pooja");
        driver.findElement(By.name("lastName")).sendKeys("A N");
        driver.findElement(By.name("emailAddress")).sendKeys("poojacherry1459@gmail.com");
        driver.findElement(By.name("phone")).sendKeys("6543219894");
        driver.findElement(By.name("password")).sendKeys("Poojaar@789");
        driver.findElement(By.name("Female")).click();
    	driver.findElement(By.xpath("//span[text() = 'Next']")).click();
    	//https://www.shoppersstack.com/merchant-signup/BENGALURU235526
    	driver.findElement(By.name("companyName")).sendKeys("Vinayaka Book house");
    	driver.findElement(By.name("companyEmail")).sendKeys("vinayaka56@gmail.com");
    	driver.findElement(By.name("companyPhone")).sendKeys("8034567894");
    	driver.findElement(By.name("gstn")).sendKeys("Vinayaka789");
    	driver.findElement(By.name("registerNumber")).sendKeys("Reg78902345");
    	driver.findElement(By.name("webAddress")).sendKeys("www.vinayabooks.com");
    	
    
    	WebElement commissionInput = driver.findElement(By.id("Commission"));
    	commissionInput.clear(); // Clear existing value
    	commissionInput.sendKeys("60"); // Enter new value
    	
    	//WebElement companyTypeDropdown = driver.findElement(By.xpath("//div[@class = 'MuiSelect-root MuiSelect-select MuiSelect-selectMenu MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input']"));
        //Select companyType = new Select(companyTypeDropdown);
        //companyType.selectByVisibleText("Books");
    	
    	WebElement companyTypeDropdown = driver.findElement(By.xpath("//div[@class = 'MuiSelect-root MuiSelect-select MuiSelect-selectMenu MuiSelect-outlined MuiInputBase-input MuiOutlinedInput-input']"));
        companyTypeDropdown.click();
        WebElement option = driver.findElement(By.xpath("//li[@data-value = 'Books']"));
        option.click();
        
        
    	driver.findElement(By.xpath("//span[text() = 'Next']")).click();
        driver.findElement(By.name("buildingInfo")).sendKeys(" Mahimappa building ");
     	driver.findElement(By.name("landmark")).sendKeys(" 2 nd main");
     	driver.findElement(By.name("streetInfo")).sendKeys("radha krishna store");
     	driver.findElement(By.name("pincode")).sendKeys("560010");
     	
     	driver.findElement(By.xpath("//div[@id = 'Country']")).click();
     	driver.findElement(By.xpath("//li[@data-value = 'India']")).click();
     	
     	
     	//WebElement stateDropdown = driver.findElement(By.xpath("//label[text() = 'State *']/following-sibling::div"));
     	//stateDropdown.click();
     	//Thread.sleep(1000);
     	
    	//WebElement karnatakaOption = driver.findElement(By.xpath("//li[text() = 'Karnataka']"));
    	//karnatakaOption.click();
     	//Thread.sleep(1000);
     	
     	
     	driver.findElement(By.xpath("//div[@id = 'State']")).click();
     	driver.findElement(By.xpath("//li[@data-value = 'Karnataka']")).click();
     	
     	driver.findElement(By.xpath("//div[@id = 'City']")).click();
     	driver.findElement(By.xpath("//li[@data-value = 'Bangalore Urban']")).click();
     	
     	
        driver.findElement(By.xpath("//input[@type='checkbox' and @name='Terms And Conditions']")).click();
         //driver.get("https://www.shoppersstack.com/merchant-signup/BENGALURU235526");
        JavascriptExecutor js11=(JavascriptExecutor) driver;
    	for(int i=0; i<3; i++)
    	{
    		js11.executeScript("window.scrollBy(0,500)");
    		Thread.sleep(2000);
    	}
    	driver.findElement(By.xpath("//input[@type='checkbox' and @class='PrivateSwitchBase-input css-1m9pwf3']")).click();
        driver.findElement(By.xpath("//button[text() = 'I Agree']")).click();
        driver.findElement(By.xpath("//span[text() = 'Finish']")).click();
        driver.get("https://www.shoppersstack.com/merchant-signup/BENGALURU235526");
        driver.findElement(By.xpath("//button[text() = 'Login']")).click();
        driver.get("https://www.shoppersstack.com/user-signin");
        
        driver.findElement(By.xpath("//button[text() = 'Merchant Login']")).click();
     // Login as Merchant
        driver.findElement(By.name("Email")).sendKeys("poojacherry1459@gmail.com");
        driver.findElement(By.name("Password")).sendKeys("Poojaar@789");
        driver.findElement(By.xpath("//span[text() = 'Login']")).click();
        driver.get("https://www.shoppersstack.com/");
        driver.findElement(By.xpath("//div[text() = 'P']")).click();
        driver.findElement(By.xpath("//*[@class = 'MuiSvgIcon-root MuiSvgIcon-fontSizeSmall css-1k33q06']")).click();
  }
}
