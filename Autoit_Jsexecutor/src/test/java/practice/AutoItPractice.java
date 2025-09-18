package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoItPractice {

	public static void main(String[] args) throws InterruptedException, Exception {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\ASUS\\git\\autoit-jsexecutor-practice\\Autoit_Jsexecutor\\target\\chromedriver.exe");

		WebDriver browser = new ChromeDriver();
		browser.manage().window().maximize();

		browser.get("https://www.naukri.com/registration/createAccount?othersrcp=22636");
		Thread.sleep(3000);

		browser.findElement(By.xpath("//div[@class='radioWrap']//div[@data-val='exp']")).click();
		Thread.sleep(2000);

		browser.findElement(By.xpath("//button[@type='button' and text()='Upload Resume']")).click();
		Thread.sleep(2000);

		Runtime.getRuntime().exec("D:\\vichu_claz\\Selenium\\AutoIT.exe");

		Thread.sleep(5000);
//		browser.quit();
	}

}
