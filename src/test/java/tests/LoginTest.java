package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless"); // Opcional, por ahora con UI
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void loginCorrecto() {
        loginPage.login("standard_user", "secret_sauce");
        
        // Comprueba que la URL contiene inventory
        assertTrue(driver.getCurrentUrl().contains("inventory"), "La URL no contiene 'inventory'. Login fallido.");
    }

    @Test
    public void loginIncorrecto() {
        loginPage.login("standard_user", "wrong_password");
        
        // Comprueba que aparece un mensaje de error
        assertTrue(loginPage.hayMensajeError(), "No ha aparecido el mensaje de error tras un login incorrecto.");
    }
}
