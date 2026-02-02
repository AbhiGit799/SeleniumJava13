import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.util.List;
import java.util.stream.Collectors;

public class ScanningAllPages {

    public static void main(String[] args) {

        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options1);
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

        //click on column
        driver.findElement(By.xpath("//tr/th[1]")).click();

        //capture all the webelements under first column
        List<WebElement> elementList = driver.findElements(By.xpath("//tr/td[1]"));

        // capture text of all the webelements into a new list
        elementList.stream().map(s -> s.getText()).forEach(System.out::println);
        List<String> originalList = elementList.stream().map(s -> s.getText()).collect(Collectors.toList());

        //sort the new list of step 3 -> sorted list
        List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());

        System.out.println();

        //compare original list vs sorted list
        for (int i = 0; i < originalList.size(); i++) {
            if (originalList.get(i).equals(sortedList.get(i))) {
                System.out.println("The list is sorted correctly: " + originalList.get(i));
            } else {
                System.out.println("The list is not sorted correctly: " + originalList.get(i) + " != " + sortedList.get(i));
            }
        }

        System.out.println();

        System.out.println("Price of Rice");

        Assert.assertTrue(originalList.equals(sortedList));

        //scan the name column with getText if text = Beans, then print the price of the Beans

        List<String> price;

        do{

            List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
            price = rows.stream().
                    filter(s -> s.getText().contains("Rice"))
                    .map(s -> getPriceVeggie(s)).collect(Collectors.toList());

            price.forEach(System.out::println);


            if(price.size()<1)
            {
                driver.findElement(By.cssSelector("[aria-label='Next']")).click();

            }

        }while(price.size()<1);


    }


    public static String getPriceVeggie(WebElement s) {
        String priceValue = s.findElement(By.xpath("following-sibling::td[1]")).getText();

        return priceValue;
    }


}
