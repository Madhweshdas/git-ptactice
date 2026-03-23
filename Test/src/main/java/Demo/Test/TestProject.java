package Demo.Test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



public class TestProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver web=new ChromeDriver();
		web.manage().window().maximize();
		//web.get("https://www.google.com/");
//		web.get("https://rahulshettyacademy.com/AutomationPractice/");
//        WebDriverWait wait=new WebDriverWait(web,Duration.ofSeconds(6));
//		WebElement radio1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='radio1']")));
//		radio1.click();
//		web.findElement(By.id("autocomplete")).sendKeys("ind");
//		web.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		List<WebElement> options=web.findElements(By.cssSelector("li[class='ui-menu-item'] div"));
//		for (WebElement option : options)
//		{
//			if(option.getText().equalsIgnoreCase("India"))
//			{
//				option.click();
//				break;
//			}
//		}
//		WebElement drop=web.findElement(By.id("dropdown-class-example"));
//		Select dropele=new Select(drop);
//		dropele.selectByValue("option2");
		double maxprice = 0.0;
		WebElement Product = null;

		web.get("https://demowebshop.tricentis.com/");
		Actions action = new Actions(web);

		WebElement electronics = web.findElement(By.xpath("(//a[@href='/electronics'])[1]"));
		action.moveToElement(electronics).build().perform();
		web.findElement(By.xpath("(//a[@href='/camera-photo'])[1]")).click();

		List<WebElement> products = web.findElements(By.xpath("//div[@class='product-item']"));
		for (WebElement product : products) {
		    // Find price relative to current product
		    WebElement element = product.findElement(By.xpath(".//span[@class='price actual-price']"));
		    String textvalue = element.getText().replaceAll("[^0-9.]", "");
		    double currentprice = Double.parseDouble(textvalue);

		    if (currentprice > maxprice) {
		        maxprice = currentprice;
		        Product = product;
		    }
		}

		if (Product != null) {
			WebElement selectedproduct = Product.findElement(By.xpath(".//h2/a"));
			String productName=selectedproduct.getText();
		    Product.click();
		    String productNameafterclick = web.findElement(By.xpath("//div/h1")).getText();
		    if (productNameafterclick.equals(productName)) {
		        System.out.println("product selected");
		    } else {
		        System.out.println("unable to select product");
		    }
		}
		}
	}




