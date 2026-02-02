import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.util.List;
import java.util.stream.Collectors;

public class Filter {

    public static void main(String[] args) {

        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options1);
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

        driver.findElement(By.id("search-field")).sendKeys("Rice");

        List<WebElement> veggies = driver.findElements(By.xpath("//tr/td[1]"));

        List<WebElement> filteredList = veggies.stream().filter(veggie->veggie.getText().contains("Rice"))
                .collect(Collectors.toList());


        Assert.assertEquals(veggies.size(), filteredList.size());


    }

}
