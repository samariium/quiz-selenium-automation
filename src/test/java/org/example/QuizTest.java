package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class QuizTest {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver",
                "C:\\WebDriver\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ✅ LIVE SERVER URL (IMPORTANT)
        driver.get("http://127.0.0.1:5500/index.html");

        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("Title: " + driver.getTitle());

        // Wait and click Start Quiz
        WebElement startBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("startBtn"))
        );
        startBtn.click();

        // Answer all questions
        while (true) {

            List<WebElement> result =
                    driver.findElements(By.id("result-screen"));

            if (!result.isEmpty() && result.get(0).isDisplayed()) {
                break;
            }

            List<WebElement> options =
                    driver.findElements(By.className("option"));

            if (!options.isEmpty()) {
                options.get(0).click();
            }
        }

        String score = driver.findElement(By.id("score")).getText();
        System.out.println("Final Score: " + score);

        driver.quit();
    }
}
