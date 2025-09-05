package ShopperTest;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shopper_Account_Login {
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
    	driver.findElement(By.xpath("//a[text() = 'Create Shopper/ Merchant']")).click();
    	driver.get("https://www.shoppersstack.com/urlhelper");
    	driver.findElement(By.name("Enter Admin Email")).sendKeys("sindum08@gmail.com");
    	
        driver.findElement(By.xpath("//*[@class = 'MuiSvgIcon-root MuiSvgIcon-fontSizeMedium css-vubbuv']")).click();
    	
    	driver.findElement(By.xpath("//span[text()='shopper Signup']")).click();
    	driver.findElement(By.name("First Name")).sendKeys("Vedavathi");
        driver.findElement(By.name("Last Name")).sendKeys("H L");
        driver.findElement(By.name("Female")).click();
        driver.findElement(By.name("Phone Number")).sendKeys("9902138815");
        driver.findElement(By.name("Email Address")).sendKeys("anjalihr34@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Anjali@123");
        driver.findElement(By.name("Confirm Password")).sendKeys("Anjali@123");
        driver.get("https://www.shoppersstack.com/signup/BENGALURU235526");
        driver.findElement(By.xpath("//input[@type='checkbox' and @id='Terms and Conditions']")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[text()='Register']")).click();
        
        driver.get("https://www.shoppersstack.com/");
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        Thread.sleep(1000);
        driver.get("https://www.shoppersstack.com/user-signin");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[text() = 'Shopper Login']")).click();
        //driver.get("https://www.shoppersstack.com/user-signin");
        // Login as Shopper
        driver.findElement(By.name("Email")).sendKeys("anjalihr34@gmail.com");
        
        driver.findElement(By.name("Password")).sendKeys("Anjali@123");
        driver.findElement(By.xpath("//span[text()='Login']")).click();
        //https://www.shoppersstack.com/
        driver.findElement(By.xpath("//a[@name = 'electronics']")).click();
        Thread.sleep(2000);
      
        driver.findElement(By.xpath("//a[text() = 'Cameras ']")).click();
        driver.get("https://www.shoppersstack.com/sub-category/camera");
        driver.findElement(By.xpath("//img[@src ='https://m.media-amazon.com/images/I/61zne3JPlQS._AC_UF1000,1000_QL80_.jpg']")).click();
        driver.get("https://www.shoppersstack.com/products_page/198");
        driver.findElement(By.xpath("//span[text() = 'add to cart']")).click();
        //https://www.shoppersstack.com/products_page/198.aai
        driver.findElement(By.xpath("//*[@id = 'cartIcon']")).click();
        driver.get("https://www.shoppersstack.com/cart");
        //remove from cart
        driver.findElement(By.xpath("//button[@class = 'MuiButtonBase-root MuiButton-root MuiButton-text MuiButton-textError MuiButton-sizeSmall MuiButton-textSizeSmall  css-1bhvu8']")).click();
        driver.findElement(By.xpath("//button[@class = 'MuiButtonBase-root MuiButton-root MuiButton-text MuiButton-textError MuiButton-sizeMedium MuiButton-textSizeMedium  css-1ap6el4']")).click();
        driver.findElement(By.xpath("//div[@class = 'MuiAvatar-root MuiAvatar-circular MuiAvatar-colorDefault css-bjoz8z']")).click();
        }
}
