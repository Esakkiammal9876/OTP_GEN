package Otp_auto;

import java.io.IOException;
import java.time.Duration;
import org.jboss.aerogear.security.otp.Totp;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Otpautomation {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://yummy-south.vercel.app/login");

		driver.findElement(By.id("contact")).sendKeys("9952845977");
		driver.findElement(By.xpath("//button")).click();

		Totp totp = new Totp("TY3JC5LJLHATMJXS");
		String otp = totp.now();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement otpField = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(By.id("otp"))
		);

		otpField.sendKeys(otp);

	}

}
