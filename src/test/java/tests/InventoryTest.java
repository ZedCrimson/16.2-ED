package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.InventoryPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventoryTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void anadirUnProductoAlCarrito() {
        loginPage.login("standard_user", "secret_sauce");
        
        inventoryPage.anadirProductoAlCarrito("sauce-labs-backpack");
        
        assertEquals(1, inventoryPage.obtenerNumeroProductosCarrito(), "El contador del carrito no muestra 1 producto.");
    }

    @Test
    public void anadirDosProductosAlCarrito() {
        loginPage.login("standard_user", "secret_sauce");
        
        inventoryPage.anadirProductoAlCarrito("sauce-labs-backpack");
        inventoryPage.anadirProductoAlCarrito("sauce-labs-bike-light");
        
        assertEquals(2, inventoryPage.obtenerNumeroProductosCarrito(), "El contador del carrito no muestra 2 productos.");
    }

    @Test
    public void botonCambiaTrasAnadirProducto() {
        loginPage.login("standard_user", "secret_sauce");
        
        inventoryPage.anadirProductoAlCarrito("sauce-labs-backpack");
        
        assertTrue(inventoryPage.apareceBotonRemove("sauce-labs-backpack"), "El botón no ha cambiado a 'Remove'.");
    }
}
