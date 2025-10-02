package week3.day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class amazon {

	public static void main(String[] args) throws InterruptedException {
		
		

		ChromeOptions options= new  ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver =new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Bags for boys");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		String number = driver.findElement(By.xpath("//span[@class='a-color-state a-text-bold']")).getText();
		System.out.println(number);
		
		driver.findElement(By.xpath("//span[@class='a-size-base a-color-base']")).click();
		driver.findElement(By.xpath("//a[@aria-label='Apply the filter Skybags to narrow results']")).click();
		driver.findElement(By.xpath("//a[@aria-label='Apply the filter Safari to narrow results']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[@class='a-dropdown-label']")).click();
	WebElement dropdown = driver.findElement(By.id("s-result-sort-select"));
	Select text=new Select(dropdown);
	text.selectByIndex(4);
	driver.findElement(By.linkText("Newest Arrivals")).click();
	String name1 = driver.findElement(By.xpath("//h2[contains(@aria-label,'Vesper 40L Laptop Backpack with Rain Cover - Blue')]")).getText();
	//System.out.println(name1);
	String name = driver.findElement(By.xpath("//div[@class='a-section a-spacing-none a-spacing-top-small s-price-instructions-style']")).getText();
	//System.out.print(name);
	String discount = driver.findElement(By.xpath("//div[@class='a-section a-spacing-none a-spacing-top-micro']")).getText();
	//System.out.print(discount);

	System.out.print(name1+name+discount);
	
	driver.close();
	}
	

}

