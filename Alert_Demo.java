package Com.Switch;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Alert_Demo {
	@Test
	public void testAlert() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
		driver.manage().window().maximize();
		
		WebElement btnAlert = driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
		btnAlert.click();
		
		//WebElement btnAlert1 = driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button"));
		//btnAlert1.click();
		
		Thread.sleep(3000);
		
		Alert al = driver.switchTo().alert();
		
		///This method is for OK tab or button 
		//driver.switchTo().alert().accept();
		//al.accept();
		
		///This method is for Cancel or Dismiss
		//driver.switchTo().alert().dismiss();
		//al.dismiss();
		
		///This method is for to send any value in the alert massage box
		//driver.switchTo().alert().sendKeys("Hello i'm yashraj mohod from this side");
		//al.sendKeys("Hello i'm yashraj mohod from this side");
		
		///This method is for to fetch the WebSite Text or Title 
		//driver.switchTo()al.getText();
		al.getText();
		
	}

}
