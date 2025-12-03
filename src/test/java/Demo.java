import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	System.setProperty("Webdriver.chrome.driver", "C:\\Users\\suraj\\eclipse-workspace\\SeleniumPractic\\src\\Driver");		
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.findElement(By.xpath("(//div[@class='YBLJE4']/following::span)[6]")).click();
	}

}
