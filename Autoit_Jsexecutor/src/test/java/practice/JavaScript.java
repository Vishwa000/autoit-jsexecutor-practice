package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript {

	public static void main(String[] args) throws Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\ASUS\\git\\autoit-jsexecutor-practice\\Autoit_Jsexecutor\\target\\chromedriver.exe");

		WebDriver browser = new ChromeDriver();
		browser.get("https://www.facebook.com/");

		WebElement login = browser.findElement(By.id("email"));
		WebElement clickLogin = browser.findElement(By.xpath("//button[text()='Log in']"));
		WebElement scrollDown = browser.findElement(By.xpath(" //span[text()=' Meta © 2025']"));

		JavascriptExecutor jScript = (JavascriptExecutor) browser;

		jScript.executeScript("arguments[0].setAttribute('value','Hello World')", login);

		Object getName = jScript.executeScript("return arguments[0].getAttribute('value')", login);
		System.out.println(getName);

		jScript.executeScript("arguments[0].click()", clickLogin);

		// scroll down

		jScript.executeScript("arguments[0].scrollIntoView(true)", scrollDown);
		Thread.sleep(2000);
		jScript.executeScript("arguments[0].scrollIntoView(false)", login);

	}

}
