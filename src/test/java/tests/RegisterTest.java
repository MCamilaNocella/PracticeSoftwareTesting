package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegisterPage;

import java.time.Duration;

public class RegisterTest {
    WebDriver driver;
    WebDriverWait wait;
    RegisterPage registerPage;
    String baseUrl = "https://practicesoftwaretesting.com/auth/register";
    String email = "mar" + (System.currentTimeMillis() %10000) + "@test.com";
    String password = "MarianaTest01.";

    @BeforeMethod
    public void setUp() {
        driver = new EdgeDriver();
        registerPage = new RegisterPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(baseUrl);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @Test
    public void shouldRegisterSuccessfully() {
        registerPage.registerUser(
                "Mariana",
                "UserOne",
                "2001-10-21",
                "Street 0001",
                "1234",
                "Buenos Aires",
                "Argentina",
                "Argentina",
                "5411223344",
                email,
                password
        );

        wait.until(ExpectedConditions.urlContains("login"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login"));
    }

}
