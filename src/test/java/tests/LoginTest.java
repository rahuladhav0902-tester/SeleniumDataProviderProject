package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import dataprovider.TestData;

public class LoginTest {

    @Test(dataProvider = "loginData", dataProviderClass = TestData.class)
    public void loginTest(String username, String password) {

        System.out.println("Running test with: " + username + " | " + password);

        WebDriver driver = new ChromeDriver();

        driver.get("https://web.rioplay.in/Account/Login/?ReturnUrl=%2F");

        // Here you will write login steps:
        driver.findElement(By.xpath("//input[@id='LoginPanel0_Username']")).sendKeys(username);
         driver.findElement(By.xpath("//div[@data-itemname='Password']//input")).sendKeys(password);
         driver.findElement(By.xpath("//form[@id='LoginPanel0_Form']//button[normalize-space()='Sign In']")).click();

        driver.quit();
    }
}
