package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class keyboardActions {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        WebElement email = driver.findElement(By.name("email"));
        WebElement pwd = driver.findElement(By.name("pass"));

        Actions actions = new Actions(driver);
        actions.sendKeys(email,"Hello World!!!!")
                .keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).click(pwd)
                .keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL)
                .build().perform();
//        pwd.clear();
        actions.keyDown(Keys.CONTROL).sendKeys("a")
                .keyUp(Keys.CONTROL).keyDown(Keys.BACK_SPACE).build().perform();
//        actions.sendKeys(Keys.chord(Keys.CONTROL,"a"),Keys.BACK_SPACE)
//                .build().perform();
    }
}


/*
Type - sendKeys()
Key Press - keyDown()
Key Release - keyUp()
Key Combination - chord()
 */