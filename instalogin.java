
package instagram;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class instalogin {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com/accounts/login/");
		driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']")).sendKeys("");
		driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys("");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//div[text()='Not now']")).click();
		driver.findElement(By.xpath("//span[text() = 'Messages']")).click();
		driver.findElement(By.xpath("//button[text()='Not Now']")).click();
		
	}

}


