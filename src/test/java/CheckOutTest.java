
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class CheckOutTest {

public static void main(String[] args) throws InterruptedException {
	ChromeOptions options = new ChromeOptions();

	options.addArguments("--disable-notification");
	options.addArguments("--guest");

	WebDriver driver = new ChromeDriver(options);
driver.manage().window().maximize();

driver.get("https://www.saucedemo.com/");

driver.findElement(By.id("user-name"))
.sendKeys("standard_user");

driver.findElement(By.id("password"))
.sendKeys("secret_sauce");

driver.findElement(By.id("login-button")).click();
Thread.sleep(3000);


driver.findElement(By.id("add-to-cart-sauce-labs-backpack"))
.click();
Thread.sleep(3000);


driver.findElement(By.className("shopping_cart_link"))
.click();

driver.findElement(By.id("checkout"))
.click();

driver.findElement(By.id("first-name"))
.sendKeys("Ajay");

driver.findElement(By.id("last-name"))
.sendKeys("Pawar");

driver.findElement(By.id("postal-code"))

.sendKeys("411028");
Thread.sleep(3000);


driver.findElement(By.id("continue"))
.click();
Thread.sleep(3000);


driver.findElement(By.id("finish"))
.click();
Thread.sleep(3000);

System.out.println("Checkout Successful");
Thread.sleep(3000);

driver.quit();
}
}
