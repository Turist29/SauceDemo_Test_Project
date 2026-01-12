package com.ahmet.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod // Testten önce yapılacak hazırlıklar
    public void setup() {
        // 1. Chrome Driver'ı otomatik ayarla
        WebDriverManager.chromedriver().setup();

        // 2. Tarayıcıyı aç
        driver = new ChromeDriver();

        // 3. Ekranı tam boy yap ve bekleme süresi ekle
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 4. Siteye git
        driver.get("https://www.saucedemo.com/");
    }

    @Test // Asıl Test Senaryosu
    public void successfulLoginTest() {
        // A. Kullanıcı adını bul ve yaz
        WebElement usernameField = driver.findElement(By.id("user-name"));
        usernameField.sendKeys("standard_user");

        // B. Şifreyi bul ve yaz
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("secret_sauce");

        // C. Login butonuna tıkla
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        // D. Doğrulama (Assertion): "Products" yazısı geldi mi?
        WebElement headerTitle = driver.findElement(By.className("title"));
        String actualText = headerTitle.getText();

        // Beklenen ile Gerçekleşen aynı mı?
        Assert.assertEquals(actualText, "Products", "Giriş başarısız oldu! Başlık eşleşmedi.");

        System.out.println("TEBRİKLER! Test Başarıyla Geçti: Giriş Başarılı!");
    }

    @AfterMethod // Test bitince yapılacaklar
    public void tearDown() {
        // Tarayıcıyı kapat
        if (driver != null) {
            driver.quit();
        }
    }
}