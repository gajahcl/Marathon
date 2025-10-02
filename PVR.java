package week3.day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class PVR {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

		ChromeOptions options= new  ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver =new ChromeDriver();
		
		driver.get("https://www.pvrcinemas.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[@class='cinemas-inactive']")).click();
		 driver.findElement(By.xpath("//span[text()='Select Cinema']")).click();
		driver.findElement(By.xpath("//span[text()='INOX National,Virugambakkam Chennai']")).click();
		driver.findElement(By.xpath("//span[text()='Tomorrow']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='SHIN-CHAN: THE SPICY KASUKABE DANCERS IN INDIA']")).click();
		driver.findElement(By.xpath("//span[text()='12:10 PM']")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//button[text()='Accept']")).click();
		driver.findElement(By.xpath("//span[@class='seat-current-pvr']")).click();
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		String text = driver.findElement(By.xpath("//div[@class='seat-number']/p")).getText();
		System.out.println(text);
		String text2 = driver.findElement(By.xpath("//div[@class='grand-tota col-md-3']//span")).getText();
		System.out.println(text2);
		driver.findElement(By.xpath("//button[@class='fb-added-btndesk']")).click();
		driver.findElement(By.xpath(("(//i[@class='pi pi-times'])[2]"))).click();
		
		String title = driver.getTitle();
		System.out.println(title);
	
		
		
}

	
	
	
	

	
}
