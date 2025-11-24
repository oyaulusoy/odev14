import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddRecord {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/webtables");

        WebElement addButton = driver.findElement(By.cssSelector("#addNewRecordButton"));
        addButton.click();

        WebElement firstNameBox = driver.findElement(By.id("firstName"));
        firstNameBox.sendKeys("Yeliz");

        WebElement lastNameBox = driver.findElement(By.id("lastName"));
        lastNameBox.sendKeys("AKSOY");


        WebElement eMailBox = driver.findElement(By.id("userEmail"));
        eMailBox.sendKeys("aksoy_yeliz@hotmail.com");

        WebElement ageBox = driver.findElement(By.id("age"));
        ageBox.sendKeys("22");

        WebElement salaryBox = driver.findElement(By.id("salary"));
        salaryBox.sendKeys("250000");

        WebElement deparmentBox = driver.findElement(By.id("department"));
        deparmentBox.sendKeys("IT");


        WebElement submitButton = driver.findElement(By.cssSelector("#submit"));
        submitButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        // elementin tıklanabilir olması için
        WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("edit-record-4")));
        editButton.click();

        //Tarayici kapatma
        driver.quit();


    }
}